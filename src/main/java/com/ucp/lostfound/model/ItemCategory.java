package com.ucp.lostfound.model;

public enum ItemCategory {
    ELECTRONICS("Electronics"),
    WALLETS("Wallets"),
    KEYS("Keys"),
    DOCUMENTS("Documents");

    private final String label;

    ItemCategory(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }

    public static ItemCategory fromLabel(String value) {
        for (ItemCategory category : values()) {
            if (category.label.equalsIgnoreCase(value) || category.name().equalsIgnoreCase(value)) {
                return category;
            }
        }
        throw new IllegalArgumentException("Unknown category: " + value);
    }

    @Override
    public String toString() {
        return label;
    }
}