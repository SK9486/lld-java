/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.payment_app;

/**
 *
 * @author sk-creations
 */
public class ATM {
    private int availabeAmt;
    private int ATMid;
    private int minBal;

    public ATM(int availabeAmt, int ATMid,int min) {
        this.availabeAmt = availabeAmt;
        this.ATMid = ATMid;
        this.minBal = min;
    }
    public int getATMid() {
        return ATMid;
    }

    public int getAvailabeAmt() {
        return availabeAmt;
    }

    public int getMinBal() {
        return minBal;
    }
    

    public void setAvailabeAmt(int availabeAmt) {
        this.availabeAmt = availabeAmt;
    }
    
//    VALIDATIONS
    public boolean validataCashAvailabiliy(int amt){
        int rem = this.getAvailabeAmt() - amt;
        if(rem >= this.minBal){
            System.out.println("Vaild Cash Availabilty");
            return true;
        }else{
            System.out.println("Valid Cash is not Available");
            return false;
        }
    }
    
    public boolean WithDrawAmt(int amt){
        if(validataCashAvailabiliy(amt)){
            System.out.println("Amount sucessfully withDrwed from the account");
             int rem = this.getAvailabeAmt() - amt;
             setAvailabeAmt(rem);
            return true;
        }else{
            System.out.println("Amount is failed to withdraw");
            return false;
        }
    }
}
