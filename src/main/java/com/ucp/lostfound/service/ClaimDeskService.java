package com.ucp.lostfound.service;

import com.ucp.lostfound.exception.EmptyFieldException;
import com.ucp.lostfound.exception.InvalidDateRangeException;
import com.ucp.lostfound.exception.InvalidRollNumberException;
import com.ucp.lostfound.exception.ItemSelectionException;
import com.ucp.lostfound.model.Claimant;
import com.ucp.lostfound.model.ItemCategory;
import com.ucp.lostfound.model.ItemStatus;
import com.ucp.lostfound.model.LostItem;
import com.ucp.lostfound.repository.ItemRepository;

import java.time.LocalDate;
import java.util.List;

public class ClaimDeskService {
    private final ItemRepository repository;
    private final ClaimValidator validator;

    public ClaimDeskService(ItemRepository repository, ClaimValidator validator) {
        this.repository = repository;
        this.validator = validator;
    }

    public LostItem logOrClaimItem(String studentName,
                                   String rollNumber,
                                   String itemTitle,
                                   String categoryText,
                                   String statusText,
                                   String foundDateText,
                                   String claimDateText,
                                   String remarks)
            throws EmptyFieldException, InvalidRollNumberException, ItemSelectionException, InvalidDateRangeException {

        validator.validateEntry(studentName, rollNumber, itemTitle, categoryText, statusText, foundDateText, claimDateText);

        String normalizedRoll = rollNumber.trim().toUpperCase();
        LocalDate foundDate = validator.parseDate(foundDateText, "Found date");
        LocalDate claimDate = (claimDateText == null || claimDateText.trim().isEmpty())
            ? null
            : validator.parseDate(claimDateText, "Claim/Return date");

        Claimant claimant = new Claimant(studentName.trim(), normalizedRoll);
        LostItem item = new LostItem(
            claimant,
            itemTitle.trim(),
            ItemCategory.fromLabel(categoryText),
            ItemStatus.fromLabel(statusText),
            foundDate,
            claimDate,
            remarks == null ? "" : remarks.trim()
        );
        return repository.save(item);
    }

    public LostItem returnItem(String rollNumber, String itemTitle, String returnDateText)
            throws EmptyFieldException, InvalidRollNumberException, ItemSelectionException, InvalidDateRangeException {

        if (rollNumber == null || rollNumber.trim().isEmpty()) {
            throw new EmptyFieldException("Roll number is required to return an item.");
        }
        String normalizedRoll = rollNumber.trim().toUpperCase();
        if (!normalizedRoll.matches("^[A-Z]{2}\\d{2}[A-Z]{4}\\d{4}$")) {
            throw new InvalidRollNumberException("Roll number must match format like L1F23BSSE0255.");
        }
        if (itemTitle == null || itemTitle.trim().isEmpty()) {
            throw new ItemSelectionException("Select or enter the item title to return.");
        }

        LostItem item = repository.findByRollAndTitle(normalizedRoll, itemTitle.trim())
            .orElseThrow(() -> new ItemSelectionException("No matching record found for return."));

        LocalDate returnDate = (returnDateText == null || returnDateText.trim().isEmpty())
            ? LocalDate.now()
            : validator.parseDate(returnDateText, "Claim/Return date");

        if (returnDate.isBefore(item.getFoundDate())) {
            throw new InvalidDateRangeException("Return date cannot be before found date.");
        }

        item.setClaimDate(returnDate);
        item.setStatus(ItemStatus.RETURNED);
        return repository.save(item);
    }

    public List<LostItem> getAllItems() {
        return repository.findAll();
    }
}