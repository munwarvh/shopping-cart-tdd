package com.tdd.test.shoppingcart;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class FruitBasket {
    private final List<Fruit> fruitList = new ArrayList<>();

    public int getBasketFruitCount() {
        return fruitList.stream().mapToInt(Fruit::getQuantity).sum();
    }

    public double getTotalBasketValue() {
        return fruitList.stream().mapToDouble( fruit -> fruit.getQuantity() * fruit.getTotalPrice()).sum();
    }

    public void addFruits(Fruit... fruits) {
        fruitList.addAll(Arrays.asList(fruits));
    }
}
