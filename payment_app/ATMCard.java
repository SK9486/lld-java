/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.payment_app;

import java.util.Scanner;

/**
 *
 * @author sk-creations
 */
public class ATMCard extends PaymentMethodBase {

    private int ATMNo;
    private int pin;
    private boolean ATMCardValidated;
    ATM atmMachine;

    ATMCard(int ATMNo, int pin, int minTrans, int maxTrnas, BankAccount bankAccount, ATM atm) {
        super(bankAccount, minTrans, maxTrnas);
        this.ATMNo = ATMNo;
        this.pin = pin;
        this.ATMCardValidated = false;
        this.atmMachine = atm;
    }

    private int getATMNo() {
        return ATMNo;
    }

    private int getPin() {
        return pin;
    }

    private boolean getATMCardValidated() {
        return this.ATMCardValidated;
    }

    private ATM getAtmMachine() {
        return atmMachine;
    }

    private void setATMCardValidated(boolean bol) {
        this.ATMCardValidated = bol;
    }

    private boolean validateDenomination(int amt) {
        if (amt % 100 == 0) {
            System.out.println("Denomination got validated");
            return true;
        }
        System.out.println("Denomonation failed");
        return false;
    }

    private boolean validateUser(int no, int pin) {
        if (no == this.getATMNo() && pin == this.getPin()) {
            this.setATMCardValidated(true);
            System.out.println("User have been validated");
            return true;
        } else {
            System.out.println("User Validation is failed");

            return false;
        }
    }

    @Override
    protected boolean validate(int amt) {
        if (super.validate(amt) && this.validateDenomination(amt)) {
            System.out.println("VALIDATED SUCESSFULLY");
            return true;
        } else {
            System.out.println("VALIDATION FAILED");
            return false;
        }
    }

    private boolean inputedUserDatasAndValidate() {
        System.out.println("users ATM account not yet verfied");
        Scanner sc = new Scanner(System.in);
        System.out.println("Entr yours ATM no : ");
        int no = sc.nextInt();
        System.out.println("Enter yours pin : ");
        int pin = sc.nextInt();
        return this.validateUser(no, pin);
    }

//    public void pay(int amt) {
//        if (this.getATMCardValidated()) {
//            if (this.validate(amt)) {
////                All vaidation done here procide with trans
//                transaction(amt);
//            } else {
//                System.out.println("PAYMENT FAILED FAILED");
//            }
//        } else {
//            boolean validated = false;
//            while (!validated) {
//                validated = this.inputedUserDatasAndValidate();
//            }
//            pay(amt);
//        }
//
//    }
    @Override
    protected void transaction(int amt) {
        int rem = this.getBankAccount().getBalance() - amt;
        if (this.getAtmMachine().WithDrawAmt(amt)) {
            this.getBankAccount().setBalance(rem);
            System.out.println("TRANSACTION COMPLETED SECCSSFULLY");
            System.out.println("BALANCE : " + this.getBankAccount().getBalance());
        } else {
            System.out.println("Transaction failed");
        }
    }
    @Override
    protected boolean authenticate() {
        boolean validated = false;
        while (!validated) {
            validated = inputedUserDatasAndValidate();
        }
        return true;
    }

}
