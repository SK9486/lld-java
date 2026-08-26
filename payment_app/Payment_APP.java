package com.mycompany.payment_app;

public class Payment_APP {

    public static void main(String[] args) {

//        // Create Bank Account
        BankAccount bc = new BankAccount(
                100000,   // balance
                1000,     // minimum balance
                "Santhosh"
        );
//
//        // Create UPI
//        UPI upi = new UPI(
//                bc,
//                20000,    // maximum transaction
//                100,      // minimum transaction
//                "sk@123", // UPI ID
//                "1234"    // password
//        );
//
//        System.out.println("===== TEST 1 : FIRST PAYMENT =====");
//        upi.pay(500);
//
//        System.out.println("\n===== TEST 2 : SECOND PAYMENT =====");
//        upi.pay(1000);
//
//        System.out.println("\n===== TEST 3 : INVALID AMOUNT =====");
//        upi.pay(50);
//
//        System.out.println("\n===== TEST 4 : LARGE AMOUNT =====");
//        upi.pay(25000);
//
//        System.out.println("\n===== FINAL ACCOUNT DETAILS =====");
//        System.out.println("Name    : " + bc.getName());
//        System.out.println("Balance : " + bc.getBalance());
        
        
        CreditCard cc = new CreditCard(
        bc,
        12345678,       // card number
        98897,          // CVV
        "23 oct 2045",  // expiry
        1000,           // minimum transaction
        20000           // maximum transaction
);
        System.out.println("\n===== CREDIT CARD TEST 1 =====");
cc.pay(2000);

System.out.println("\n===== CREDIT CARD TEST 2 =====");
cc.pay(3000);

System.out.println("\n===== CREDIT CARD TEST 3 =====");
cc.pay(500);
    }
}