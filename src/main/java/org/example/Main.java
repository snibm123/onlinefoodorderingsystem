package org.example;

public class Main {

    public static void main(String[] args) {

        try {

            FoodItem pizza = new Pizza("Pizza", 250, 2);

            pizza.displayItemDetails();

            System.out.println("Tax: 10%");

            System.out.println(
                    "Total Price: " + pizza.calculateTotalPrice()
            );

        } catch (InvalidQuantityException e) {

            System.out.println("Exception: " + e.getMessage());

        } catch (InvalidPriceException e) {

            System.out.println("Exception: " + e.getMessage());

        } finally {

            System.out.println("Order processing completed");
        }
    }
}