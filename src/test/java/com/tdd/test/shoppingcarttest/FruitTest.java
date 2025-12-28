package com.tdd.test.shoppingcarttest;

import com.tdd.test.shoppingcart.Fruit;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

public class FruitTest {

    @Test
    public void testAddNegativeQuantityAtConstruction() {
        assertThat(catchThrowable( () -> new Fruit("apple", -1, 5.0)))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessage("Fruit quantity cannot be negative or zero,must be one at least");
    }

    @Test
    public void testAddNegativePriceAtConstruction() { // BECAUSE OF TEST CASE ISOLATION 2 cases separated ..
        assertThat(catchThrowable( () -> new Fruit("apple", 1, -5.0)))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessage("Fruit price cannot be negative or zero,must be one at least");
    }


}
