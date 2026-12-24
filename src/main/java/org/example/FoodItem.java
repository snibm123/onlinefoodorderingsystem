package org.example;

public abstract class FoodItem {

    protected String itemName;
    protected double price;
    protected int quantity;

    public FoodItem(String itemName, double price, int quantity)
            throws InvalidQuantityException, InvalidPriceException {

        if (quantity <= 0) {
            throw new InvalidQuantityException(
                    "Quantity cannot be zero or negative!");
        }

        if (price <= 0) {
            throw new InvalidPriceException(
                    "Price cannot be zero or negative!");
        }

        this.itemName = itemName;
        this.price = price;
        this.quantity = quantity;
    }

    // Abstract method
    public abstract double calculateTotalPrice();

    // Concrete method
    public void displayItemDetails() {

        System.out.println("Item: " + itemName);
        System.out.println("Price: " + price);
        System.out.println("Quantity: " + quantity);
    }
}