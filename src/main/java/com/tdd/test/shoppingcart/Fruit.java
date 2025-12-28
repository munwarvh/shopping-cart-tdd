package com.tdd.test.shoppingcart;

public class Fruit {

    private String fruitName;
    private int quantity;
    private double totalPrice;

    public Fruit(String fruitName, int quantity, double  totalPrice) {
        if (quantity <= 0 )
            throw new IllegalArgumentException("Fruit quantity cannot be negative or zero,must be one at least");
        if ( totalPrice <= 0)
            throw new IllegalArgumentException("Fruit price cannot be negative or zero,must be one at least");
        this.fruitName = fruitName;
        this.quantity = quantity;
        this.totalPrice = totalPrice;
    }

    public int getQuantity() {
        return quantity;
    }


    public double getTotalPrice() {
        return totalPrice;
    }

}