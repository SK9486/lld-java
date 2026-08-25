/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.payment_app;

/**
 *
 * @author sk-creations
 */
public class Payment_APP {

    public static void main(String[] args) {
        System.out.println("Hello World!");
        BankAccount bc = new BankAccount(100000, 1000, "Santhosh");
        UPI upi = new UPI(bc, 20000, 100, "sk@123");
        CreditCard cc = new CreditCard(bc, 12345678,98897, "23 oct 2045", 1000);
        Cash ch = new Cash(bc, 200000);
    }
}

