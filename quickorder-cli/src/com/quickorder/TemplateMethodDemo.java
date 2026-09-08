package com.quickorder;

abstract class OrderFulfillmentTemplate {
    public final void fulfill() {
        verifyPayment();
        packItems(); // Custom step
        shipOrder();
    }
    private void verifyPayment() { System.out.println("Step 1: Payment verified."); }
    protected abstract void packItems();
    private void shipOrder() { System.out.println("Step 3: Dispatched to delivery truck."); }
}

class PhysicalFulfillment extends OrderFulfillmentTemplate {
    protected void packItems() { System.out.println("Step 2: Boxed with foam padding."); }
}

public class TemplateMethodDemo {
    public static void main(String[] args) {
        OrderFulfillmentTemplate order = new PhysicalFulfillment();
        order.fulfill();
    }
}
