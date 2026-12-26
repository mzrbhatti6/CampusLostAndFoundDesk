package com.ucp.lostfound.model;

public enum ItemStatus {
    MATCHED("Matched"),
    UNCLAIMED("Unclaimed"),
    RETURNED("Returned");

    private final String label;

    ItemStatus(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }

    public static ItemStatus fromLabel(String value) {
        for (ItemStatus status : values()) {
            if (status.label.equalsIgnoreCase(value) || status.name().equalsIgnoreCase(value)) {
                return status;
            }
        }
        throw new IllegalArgumentException("Unknown status: " + value);
    }

    @Override
    public String toString() {
        return label;
    }
}