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
    private int availabeCashInMachine;
    private int ATMId;
    private int minAvailableCash;

    ATM(int availabeAmt, int ATMid,int min) {
        this.availabeCashInMachine = availabeAmt;
        this.ATMId = ATMid;
        this.minAvailableCash = min;
    }
    public int getATMid() {
        return ATMId;
    }

    public int getAvailabeCashInMachine() {
        return availabeCashInMachine;
    }

    public int getMinAvailableCash() {
        return minAvailableCash;
    }
    

    public void setAvailabeAmt(int availabeAmt) {
        this.availabeCashInMachine = availabeAmt;
    }
    
//    VALIDATIONS
    public boolean validataCashAvailabiliy(int amt){
        int rem = this.getAvailabeCashInMachine()- amt;
        if(rem >= this.getMinAvailableCash()){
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
             int rem = this.getAvailabeCashInMachine() - amt;
             setAvailabeAmt(rem);
            return true;
        }else{
            System.out.println("Amount is failed to withdraw");
            return false;
        }
    }
}
