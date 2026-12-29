package com.shopeasy;

public class App {

    public String placeOrder(String product) {

        if (product == null || product.isEmpty()) {
            return "Invalid product";
        }

        return "Order placed successfully for " + product;
    }

    public static void main(String[] args) {

        App app = new App();

        String result = app.placeOrder("Laptop");

        System.out.println(result);
    }
}
