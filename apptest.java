package com.shopeasy;

import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class AppTest {

    @Test
    public void testPlaceOrder() {

        App app = new App();

        String result = app.placeOrder("Laptop");

        assertEquals(
            "Order placed successfully for Laptop",
            result
        );
    }
}
