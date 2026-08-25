/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.payment_app;

/**
 *
 * @author sk-creations
 */
public class BankAccount {
    private int balance;
    private int minBalance;
    private String name;

    public BankAccount(int balance,int min,String str) {
        this.balance = balance;
        this.minBalance = min;
        this.name = str;
    }

    public void setBalance(int balance) {
        this.balance = balance;
    }

    public int getMinBalance() {
        return minBalance;
    }
    
    
    public int getBalance() {
        return balance;
    }

    public String getName() {
        return name;
    }
    
    public void pay(payMethods method,int amt){
        method.pay(amt);
    }
    
}

abstract class payMethods{
    BankAccount acc;
    abstract public void pay(int amt);
}