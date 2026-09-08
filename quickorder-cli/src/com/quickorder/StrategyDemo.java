package com.quickorder;

interface DiscountStrategy { double applyDiscount(double total); }

class NoDiscountStrategy implements DiscountStrategy {
    public double applyDiscount(double total) { return total; }
}

class StudentDiscountStrategy implements DiscountStrategy {
    public double applyDiscount(double total) { return total * 0.90; } // 10% off
}

class CheckoutContext {
    private DiscountStrategy strategy;
    public CheckoutContext(DiscountStrategy strategy) { this.strategy = strategy; }
    public void setStrategy(DiscountStrategy strategy) { this.strategy = strategy; }
    public double calculateTotal(double total) { return strategy.applyDiscount(total); }
}

public class StrategyDemo {
    public static void main(String[] args) {
        CheckoutContext ctx = new CheckoutContext(new NoDiscountStrategy());
        System.out.println("[Strategy] Standard: " + ctx.calculateTotal(2000));
        ctx.setStrategy(new StudentDiscountStrategy());
        System.out.println("[Strategy] Student Discount: " + ctx.calculateTotal(2000));
    }
}
