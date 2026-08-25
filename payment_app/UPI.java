/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.payment_app;

/**
 *
 * @author sk-creations
 */
public class UPI extends payMethods{
    private BankAccount bankAccount;
    private int maxTrans;
    private String UPIAcc;
    UPI(BankAccount acc,int max,int min,String upi){
        this.bankAccount = acc;
        this.maxTrans = max;
        this.UPIAcc =  upi;
    }

    public String getUPIAcc() {
        return UPIAcc;
    }


    public int getMaxTrans() {
        return maxTrans;
    }

    public BankAccount getBankAccount() {
        return bankAccount;
    }
    
    
    @Override
    public void pay(int amt) {
       int rem = this.getBankAccount().getBalance() - amt;
        if(rem < 0 || rem < bankAccount.getMinBalance()){
            System.out.println("FAILED : ");
            System.out.println("Payment failed insuffient balance");
        }else if(amt > maxTrans){
            System.out.println("FAILED : ");
            System.out.println("You can send at max : "+this.getMaxTrans()+" amt only");
        }else{
            System.out.println("SUCCIED : ");
            System.out.println("UPI PAYMENTS");
            this.getBankAccount().setBalance(rem);
            System.out.println("AMOUNT : "+amt);
            System.out.println("REMAINING : "+this.getBankAccount().getBalance());
            System.out.println("ACCOUNT : "+this.getBankAccount().getName());
            System.out.println("UPI ACCOUNT : "+this.getUPIAcc());
        }
    }
    
}
