package com.foodapp.exception;

// Unchecked: asking for a dish that doesn't exist is a mistake in the calling code
public class ItemNotFoundException extends RuntimeException {
    private static final long serialVersionUID = 1L;

    private final String itemName;

    public ItemNotFoundException(String itemName) {
        super(itemName + " is not on the menu");
        this.itemName = itemName;
    }

    public String getItemName() {
        return itemName;
    }
}
