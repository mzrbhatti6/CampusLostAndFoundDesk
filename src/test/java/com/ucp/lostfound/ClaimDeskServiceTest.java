package com.ucp.lostfound;

import com.ucp.lostfound.exception.EmptyFieldException;
import com.ucp.lostfound.exception.InvalidDateRangeException;
import com.ucp.lostfound.exception.InvalidRollNumberException;
import com.ucp.lostfound.exception.ItemSelectionException;
import com.ucp.lostfound.model.ItemStatus;
import com.ucp.lostfound.model.LostItem;
import com.ucp.lostfound.repository.InMemoryItemRepository;
import com.ucp.lostfound.service.ClaimDeskService;
import com.ucp.lostfound.service.ClaimValidator;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ClaimDeskServiceTest {
    private InMemoryItemRepository repository;
    private ClaimDeskService service;

    @BeforeEach
    void setUp() {
        repository = new InMemoryItemRepository();
        service = new ClaimDeskService(repository, new ClaimValidator());
    }

    @Test
    void shouldLogValidClaimItem() throws Exception {
        LostItem item = service.logOrClaimItem(
            "Mazhar Hussain", "L1F23BSSE0255", "Wallet",
            "Wallets", "Matched", "2026-12-20", "2026-12-24", "CS Lab"
        );
        assertEquals(ItemStatus.MATCHED, item.getStatus());
        assertEquals(1, service.getAllItems().size());
    }

    @Test
    void shouldRejectEmptyName() {
        assertThrows(EmptyFieldException.class, () -> service.logOrClaimItem(
            "  ", "L1F23BSSE0255", "Keys", "Keys", "Unclaimed", "2026-12-20", "", ""
        ));
    }

    @Test
    void shouldRejectInvalidRollNumber() {
        assertThrows(InvalidRollNumberException.class, () -> service.logOrClaimItem(
            "Ahmed Ali", "12345", "Charger", "Electronics", "Matched", "2026-12-20", "", ""
        ));
    }

    @Test
    void shouldRejectClaimDateBeforeFoundDate() {
        assertThrows(InvalidDateRangeException.class, () -> service.logOrClaimItem(
            "Ahmed Ali", "L1F23BSSE0132", "Charger", "Electronics", "Matched", "2026-12-22", "2026-12-20", ""
        ));
    }

    @Test
    void shouldReturnExistingItem() throws Exception {
        service.logOrClaimItem(
            "Ahmed Ali", "L1F23BSSE0132", "Charger", "Electronics", "Unclaimed", "2026-12-20", "", ""
        );
        LostItem returnedItem = service.returnItem("L1F23BSSE0132", "Charger", "2026-12-25");
        assertEquals(ItemStatus.RETURNED, returnedItem.getStatus());
    }

    @Test
    void shouldThrowWhenReturningMissingItem() {
        assertThrows(ItemSelectionException.class, () -> service.returnItem(
            "L1F23BSSE0132", "Missing Item", "2026-12-25"
        ));
    }
}