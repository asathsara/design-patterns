package com.quickorder;

interface Invoice { void print(); }
interface Notifier { void send(String msg); }

class LocalInvoice implements Invoice { 
    public void print() { System.out.println("[Local Invoice] Total in LKR (Tax exempt)"); } 
}
class LocalNotifier implements Notifier { 
    public void send(String msg) { System.out.println("[Local SMS] " + msg); } 
}

class GlobalInvoice implements Invoice { 
    public void print() { System.out.println("[Global Invoice] Total in USD (VAT applied)"); } 
}
class GlobalNotifier implements Notifier { 
    public void send(String msg) { System.out.println("[Global Email] " + msg); } 
}

interface RegionFactory {
    Invoice createInvoice();
    Notifier createNotifier();
}

class LocalRegionFactory implements RegionFactory {
    public Invoice createInvoice() { return new LocalInvoice(); }
    public Notifier createNotifier() { return new LocalNotifier(); }
}

public class AbstractFactoryDemo {
    public static void main(String[] args) {
        RegionFactory rf = new LocalRegionFactory();
        rf.createInvoice().print();
        rf.createNotifier().send("Order ready");
    }
}
