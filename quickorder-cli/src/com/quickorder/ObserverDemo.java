package com.quickorder;
import java.util.ArrayList;
import java.util.List;

interface OrderObserver { void update(String status); }

class SmsNotifier implements OrderObserver {
    public void update(String status) { System.out.println("[SMS Alert] Status: " + status); }
}

class OrderStatusSubject {
    private List<OrderObserver> observers = new ArrayList<>();
    public void attach(OrderObserver o) { observers.add(o); }
    public void notifyAll(String status) {
        for (OrderObserver o : observers) o.update(status);
    }
}

public class ObserverDemo {
    public static void main(String[] args) {
        OrderStatusSubject tracker = new OrderStatusSubject();
        tracker.attach(new SmsNotifier());
        tracker.notifyAll("PACKED_AND_DISPATCHED");
    }
}
