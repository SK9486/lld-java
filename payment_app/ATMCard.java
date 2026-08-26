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
public class ATMCard {
    private int ATMNo;
    private int pin;
    private int minTrans;
    private int maxTrans;
    private boolean ATMCardValidated;
    BankAccount bankAccount;
    ATM atmMachine;
    

    public ATMCard(int ATMNo, int pin, int minTrans, int maxTrnas,BankAccount bankAccount,ATM atm) {
        this.ATMNo = ATMNo;
        this.pin = pin;
        this.minTrans = minTrans;
        this.maxTrans = maxTrnas;
        this.ATMCardValidated= false;
        this.bankAccount = bankAccount;
        this.atmMachine = atm;
    }

    private int getATMNo() {
        return ATMNo;
    }

    public int getMaxTrans() {
        return maxTrans;
    }

    public BankAccount getBankAccount() {
        return bankAccount;
    }

    public int getMinTrans() {
        return minTrans;
    }

    private int getPin() {
        return pin;
    }
    private boolean getATMCardValidated() {
        return this.ATMCardValidated;
    }

    public ATM getAtmMachine() {
        return atmMachine;
    }
    

    
    
    private void setATMCardValidated(boolean bol){
        this.ATMCardValidated = bol;
    }
    
    private boolean validateAmt(int amt){
        if(amt > this.bankAccount.getBalance()){
            System.out.println("Amt should be less than balance . BALANCE : "+this.bankAccount.getBalance());
            return false;
        }else if(amt <= 0){
            System.out.println("Amt should be positive");
            return false;
        }else{
            System.out.println("Amt have been validated");
            return true;
        }
    }
     private boolean validateMinAndMaxTrans(int amt){
        int max = this.getMaxTrans();
        int min = this.getMinTrans();
        if(amt > max || amt < min){
            System.out.println("Amt should meet up the min and max amt condtions maxAmt : "+max+" minAmt : "+min);
            return false;
        }
        System.out.println("Amt min and max trans account validated");
        return true;
        
    }
     private boolean validateMinBalance(int amt){
        int rem = this.getBankAccount().getBalance() - amt;
        if(rem >= this.getBankAccount().getMinBalance()){
            System.out.println("Minimum balance got evaluvated");
            return true;
        }else{
            System.out.println("Minium Balance exided");
            return false;
        }
    }
     
     private boolean validateDenomination(int amt){
         if(amt % 100 == 0){
             System.out.println("Denomination got validated");
             return true;
         }
         System.out.println("Denomonation failed");
         return false;
    }
     
     
     private boolean validateUser(int no,int pin){
         if(no == this.getATMNo() && pin == this.getPin()){
             this.setATMCardValidated(true);
             System.out.println("User have been validated");
             return true;
         }else{
             System.out.println("User Validation is failed");
             
             return false;
         }
     }
     
    public boolean validate(int amt){
        if(this.validateAmt(amt) && this.validateMinAndMaxTrans(amt) && this.validateMinBalance(amt) && this.validateDenomination(amt)){
            System.out.println("VALIDATED SUCESSFULLY");
            return true;
        }else{
            System.out.println("VALIDATION FAILED");
            return false;
        }
    }
    
    public boolean inputedUserDatasAndValidate(){
         System.out.println("users ATM account not yet verfied");
         Scanner sc = new Scanner(System.in);
         System.out.println("Entr yours ATM no : ");
         int no = sc.nextInt();
         System.out.println("Enter yours pin : ");
         int pin = sc.nextInt();
         return this.validateUser(no,pin);
    }
    
    public void pay(int amt){
        if(this.getATMCardValidated()){
            if(this.validate(amt)){
//                All vaidation done here procide with trans
                  transaction(amt);
            }else{
                System.out.println("PAYMENT FAILED FAILED");
            }
        }else{
            boolean validated = false;
            while(!validated){
                validated = this.inputedUserDatasAndValidate();
            }
            pay(amt);
        }
       
    }
    private void transaction(int amt){
        int rem = this.getBankAccount().getBalance() - amt;
        if(this.getAtmMachine().WithDrawAmt(amt)){
            this.getBankAccount().setBalance(rem);
            System.out.println("TRANSACTION COMPLETED SECCSSFULLY");
            System.out.println("BALANCE : "+this.getBankAccount().getBalance());
        }else{
            System.out.println("Transaction failed");
        }
        
    }
    
    
    
    
    
}
