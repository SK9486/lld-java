/*
     * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
     * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.payment_app;

/**
 *
 * @author sk-creations
 */
public abstract class PaymentMethodBase{

    private BankAccount bankAccount;
    private int minTrans;
    private int maxTrans;

    public PaymentMethodBase(BankAccount bankAccount, int minTrans, int maxTrans) {
        this.bankAccount = bankAccount;
        this.minTrans = minTrans;
        this.maxTrans = maxTrans;
    }

    public BankAccount getBankAccount() {
        return bankAccount;
    }

    public int getMaxTrans() {
        return maxTrans;
    }

    public int getMinTrans() {
        return minTrans;
    }

    protected boolean validateAmt(int amt) {
        if (amt > this.getBankAccount().getBalance()) {
            System.out.println("Amt should be less than balance . BALANCE : " + this.getBankAccount().getBalance());
            return false;
        } else if (amt <= 0) {
            System.out.println("Amt should be positive");
            return false;
        } else {
            System.out.println("Amt have been validated");
            return true;
        }
    }

    protected boolean validateMinAndMaxTrans(int amt) {
        int max = this.getMaxTrans();
        int min = this.getMinTrans();
        if (amt > max || amt < min) {
            System.out.println("Amt should meet up the min and max amt condtions maxAmt : " + max + " minAmt : " + min);
            return false;
        }
        System.out.println("Amt min and max trans account validated");
        return true;

    }

    protected boolean validateMinBalance(int amt) {
        int rem = this.getBankAccount().getBalance() - amt;
        if (rem >= this.getBankAccount().getMinBalance()) {
            System.out.println("Minimum balance got evaluvated");
            return true;
        } else {
            System.out.println("Minium Balance exided");
            return false;
        }
    }

    protected boolean validate(int amt) {
        if (this.validateAmt(amt) && this.validateMinAndMaxTrans(amt) && this.validateMinBalance(amt)) {
            System.out.println("VALIDATED SUCESSFULLY");
            return true;
        } else {
            System.out.println("VALIDATION FAILED");
            return false;
        }
    }

    protected abstract boolean authenticate();

    protected abstract void transaction(int amt);

    public void pay(int amt) {

        if (!authenticate()) {
            System.out.println("AUTHENTICATION FAILED");
            return;
        }

        if (!validate(amt)) {
            System.out.println("PAYMENT FAILED");
            return;
        }

        transaction(amt);
    }

}
