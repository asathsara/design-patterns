package com.quickorder;

interface PaymentGateway { void pay(double lkrAmount); }

class OldBankApi {
    public void sendTransferInCents(long cents) {
        System.out.println("[Legacy Bank Core] Settled cents: " + cents);
    }
}

class BankAdapter implements PaymentGateway {
    private OldBankApi bankApi = new OldBankApi();
    public void pay(double lkrAmount) {
        bankApi.sendTransferInCents((long) (lkrAmount * 100));
    }
}

public class AdapterDemo {
    public static void main(String[] args) {
        PaymentGateway gateway = new BankAdapter();
        gateway.pay(2500.0);
    }
}
