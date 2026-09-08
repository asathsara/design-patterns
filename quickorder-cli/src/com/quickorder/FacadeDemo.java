package com.quickorder;

class QuickOrderFacade {
    public void placeOrder(String itemType, double price) {
        System.out.println("=== QuickOrderFacade Starting Process ===");
        System.out.println("Currency: " + AppConfig.getInstance().getCurrency());
        Product p = ProductFactory.createProduct(itemType);
        System.out.println("Selected: " + p.getName());

        PaymentGateway bank = new BankAdapter();
        bank.pay(p.getPrice());

        OrderStatusSubject tracker = new OrderStatusSubject();
        tracker.attach(new SmsNotifier());
        tracker.notifyAll("PROCESSING");

        OrderFulfillmentTemplate fulfillment = new PhysicalFulfillment();
        fulfillment.fulfill();

        tracker.notifyAll("COMPLETED");
        System.out.println("=== QuickOrderFacade Process Finished ===");
    }
}

public class FacadeDemo {
    public static void main(String[] args) {
        QuickOrderFacade facade = new QuickOrderFacade();
        facade.placeOrder("BOOK", 1500.0);
    }
}
