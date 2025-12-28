package com.tdd.test.shoppingcarttest;

import com.tdd.test.shoppingcart.Fruit;
import com.tdd.test.shoppingcart.FruitBasket;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;


public class FruitBasketTest {
    FruitBasket fruitBasket;

    @BeforeEach
    public void setUp() {
        fruitBasket = new FruitBasket();
    }

    @Test
    public void testFruitBasketEmpty() {
        assertThat(fruitBasket.getBasketFruitCount()).isEqualTo(0);
    }

    @Test
    public void testAddSingleFruitToBasket() {
        assertTotal(7.0, new Fruit("orange", 1, 7.0));

    }

    @Test
    public void testAddMultipleFruitsToBasket() {
        assertTotal(12.0, new Fruit("apple", 1, 5.0),
            new Fruit("orange", 1, 7.0));
    }

    @Test
    public void testAddSingleFruitTwice() {
        assertTotal(10.0, new Fruit("apple", 1, 5.0),
                                        new Fruit("apple", 1, 5.0));
    }

    @Test
    public void testAddTwoApplesTwoOrangesToBasket() {
        assertTotal(24.0, new Fruit("apple", 2, 5.0),
                                      new Fruit("orange", 2, 7.0));
    }

    // if just a single assertion helper it's OK to keep here for now ..
    private void assertTotal(double totalExpected, Fruit... fruits) {
        fruitBasket.addFruits(fruits);
        assertThat(fruitBasket.getTotalBasketValue()).isEqualTo(totalExpected);
    }

}