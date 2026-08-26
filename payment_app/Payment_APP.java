package com.mycompany.payment_app;

public class Payment_APP {

    public static void main(String[] args) {
        BankAccount bacc = new BankAccount(10000, 1000, "Santhosh");
        ATM atm = new ATM(100000, 101, 1000);
        CreditCard ccard = new CreditCard(bacc, 1234, 1111, "2026", 1000, 100000);
        ATMCard acard = new ATMCard(1, 123, 100,10000, bacc, atm);
        UPI upi = new UPI(bacc, 1,50000,"sk@123","12345");
        ccard.pay(10000);
        acard.pay(100);
        upi.pay(100);
        upi.pay(100);
                
    }
}