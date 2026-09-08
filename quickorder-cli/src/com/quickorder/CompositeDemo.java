package com.quickorder;
import java.util.ArrayList;
import java.util.List;

interface CartItem { double getPrice(); }

class SingleItem implements CartItem {
    private double price;
    public SingleItem(double price) { this.price = price; }
    public double getPrice() { return price; }
}

class ComboPackage implements CartItem {
    private List<CartItem> children = new ArrayList<>();
    public void add(CartItem item) { children.add(item); }
    public double getPrice() {
        double total = 0;
        for (CartItem item : children) total += item.getPrice();
        return total;
    }
}

public class CompositeDemo {
    public static void main(String[] args) {
        ComboPackage bundle = new ComboPackage();
        bundle.add(new SingleItem(1200));
        bundle.add(new SingleItem(800));
        System.out.println("[Composite] Bundle Total Price: " + bundle.getPrice());
    }
}
