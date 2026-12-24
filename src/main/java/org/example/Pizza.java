package org.example;

public class Pizza extends FoodItem {

    public Pizza(String itemName, double price, int quantity)
            throws InvalidQuantityException, InvalidPriceException {

        super(itemName, price, quantity);
    }

    @Override
    public double calculateTotalPrice() {

        double total = price * quantity;

        double tax = total * 0.10;

        return total + tax;
    }
}