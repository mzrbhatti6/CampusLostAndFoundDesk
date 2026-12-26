package com.ucp.lostfound.service;

import com.ucp.lostfound.exception.EmptyFieldException;
import com.ucp.lostfound.exception.InvalidDateRangeException;
import com.ucp.lostfound.exception.InvalidRollNumberException;
import com.ucp.lostfound.exception.ItemSelectionException;
import com.ucp.lostfound.model.ItemCategory;
import com.ucp.lostfound.model.ItemStatus;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.regex.Pattern;

public class ClaimValidator {
    private static final Pattern ROLL_PATTERN = Pattern.compile("^[A-Z]{2}\\d{2}[A-Z]{4}\\d{4}$");

    public void validateEntry(String studentName,
                              String rollNumber,
                              String itemTitle,
                              String categoryText,
                              String statusText,
                              String foundDateText,
                              String claimDateText)
            throws EmptyFieldException, InvalidRollNumberException, ItemSelectionException, InvalidDateRangeException {

        if (isBlank(studentName)) {
            throw new EmptyFieldException("Student name is required.");
        }
        if (isBlank(rollNumber)) {
            throw new EmptyFieldException("Roll number is required.");
        }
        if (isBlank(itemTitle)) {
            throw new EmptyFieldException("Item title is required.");
        }
        if (isBlank(foundDateText)) {
            throw new EmptyFieldException("Found date is required (YYYY-MM-DD).");
        }

        String normalizedRoll = rollNumber.trim().toUpperCase();
        if (!ROLL_PATTERN.matcher(normalizedRoll).matches()) {
            throw new InvalidRollNumberException("Roll number must match format like L1F23BSSE0255.");
        }

        try {
            ItemCategory.fromLabel(categoryText);
            ItemStatus.fromLabel(statusText);
        } catch (IllegalArgumentException ex) {
            throw new ItemSelectionException(ex.getMessage());
        }

        LocalDate foundDate = parseDate(foundDateText, "Found date");
        if (!isBlank(claimDateText)) {
            LocalDate claimDate = parseDate(claimDateText, "Claim/Return date");
            if (claimDate.isBefore(foundDate)) {
                throw new InvalidDateRangeException("Claim/Return date cannot be before found date.");
            }
        }
    }

    public LocalDate parseDate(String rawDate, String fieldName) throws InvalidDateRangeException {
        try {
            return LocalDate.parse(rawDate.trim());
        } catch (DateTimeParseException ex) {
            throw new InvalidDateRangeException(fieldName + " must be in YYYY-MM-DD format.");
        }
    }

    private boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }
}