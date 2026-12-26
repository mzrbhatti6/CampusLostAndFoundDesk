package com.ucp.lostfound.model;

import java.time.LocalDate;

public class LostItem {
    private final Claimant claimant;
    private final String itemTitle;
    private final ItemCategory category;
    private ItemStatus status;
    private final LocalDate foundDate;
    private LocalDate claimDate;
    private String remarks;

    public LostItem(Claimant claimant,
                    String itemTitle,
                    ItemCategory category,
                    ItemStatus status,
                    LocalDate foundDate,
                    LocalDate claimDate,
                    String remarks) {
        this.claimant = claimant;
        this.itemTitle = itemTitle;
        this.category = category;
        this.status = status;
        this.foundDate = foundDate;
        this.claimDate = claimDate;
        this.remarks = remarks;
    }

    public Claimant getClaimant() { return claimant; }
    public String getStudentName() { return claimant.getFullName(); }
    public String getRollNumber() { return claimant.getRollNumber(); }
    public String getItemTitle() { return itemTitle; }
    public ItemCategory getCategory() { return category; }
    public ItemStatus getStatus() { return status; }
    public LocalDate getFoundDate() { return foundDate; }
    public LocalDate getClaimDate() { return claimDate; }
    public String getRemarks() { return remarks; }

    public void setStatus(ItemStatus status) { this.status = status; }
    public void setClaimDate(LocalDate claimDate) { this.claimDate = claimDate; }
    public void setRemarks(String remarks) { this.remarks = remarks; }
}