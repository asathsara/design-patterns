package com.quickorder;

interface Product {
    String getName();
    double getPrice();
}

class Book implements Product {
    public String getName() { return "Design Patterns Java"; }
    public double getPrice() { return 1500.0; }
}

class Gadget implements Product {
    public String getName() { return "Wireless Mouse"; }
    public double getPrice() { return 3000.0; }
}

class ProductFactory {
    public static Product createProduct(String type) {
        if ("BOOK".equalsIgnoreCase(type)) return new Book();
        if ("GADGET".equalsIgnoreCase(type)) return new Gadget();
        throw new IllegalArgumentException("Unknown type: " + type);
    }
}

public class FactoryMethodDemo {
    public static void main(String[] args) {
        Product p = ProductFactory.createProduct("BOOK");
        System.out.println("[Factory Method] Created: " + p.getName() + " | Price: " + p.getPrice());
    }
}
