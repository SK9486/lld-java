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
public class UPI{
    private BankAccount bankAccount;
    private int maxTrans;
    private String UPIAcc;
    private String password;
    private int minTrans;
    private int maxTrnas;
    private boolean UPIValidated;
    UPI(BankAccount acc,int max,int min,String upi,String pass){
        this.bankAccount = acc;
        this.maxTrans = max;
        this.minTrans = min;
        this.UPIAcc =  upi;
        this.password = pass;
        this.UPIValidated = false;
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

    public int getMinTrans() {
        return minTrans;
    }
    public boolean getUPIValudated(){
        return this.UPIValidated;
    }
    public void setUPIValidated(boolean UPIValidated) {
        this.UPIValidated = UPIValidated;
    }
    
    
    
    
//    VALIDATION
    private boolean validateUser(String user,String pass){
        if(user.equals(this.UPIAcc) && pass.equals(this.password)){
            System.out.println("USER VALIDATED SUCCESSFULLY");
            this.setUPIValidated(true);
            return true;
        }
        System.out.println("USER VALIDATION FAILED ");
        return false;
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
    
    
    public boolean validate(int amt){
        if(this.validateAmt(amt) && this.validateMinAndMaxTrans(amt) && this.validateMinBalance(amt)){
            System.out.println("VALIDATED SUCESSFULLY");
            return true;
        }else{
            System.out.println("VALIDATION FAILED");
            return false;
        }
    }
    
//    PAYMENTS
    
    public void pay(int amt){
        if(this.getUPIValudated()){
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
    
    public boolean inputedUserDatasAndValidate(){
         System.out.println("users UPI account not yet verfied");
         Scanner sc = new Scanner(System.in);
         System.out.println("Entr yours UPI no : ");
         String user = sc.nextLine();
         System.out.println("Enter yours pin : ");
         String pass = sc.nextLine();
         return this.validateUser(user,pass);
    }
    
    
    private void transaction(int amt){
        int rem = this.getBankAccount().getBalance() - amt;
        this.getBankAccount().setBalance(rem);
        System.out.println("TRANSACTION COMPLETED SECCSSFULLY");
        System.out.println("BALANCE : "+this.getBankAccount().getBalance());
    }
    
    
//    @Override
//    public void pay(int amt) {
//       int rem = this.getBankAccount().getBalance() - amt;
//        if(rem < 0 || rem < bankAccount.getMinBalance()){
//            System.out.println("FAILED : ");
//            System.out.println("Payment failed insuffient balance");
//        }else if(amt > maxTrans){
//            System.out.println("FAILED : ");
//            System.out.println("You can send at max : "+this.getMaxTrans()+" amt only");
//        }else{
//            System.out.println("SUCCIED : ");
//            System.out.println("UPI PAYMENTS");
//            this.getBankAccount().setBalance(rem);
//            System.out.println("AMOUNT : "+amt);
//            System.out.println("REMAINING : "+this.getBankAccount().getBalance());
//            System.out.println("ACCOUNT : "+this.getBankAccount().getName());
//            System.out.println("UPI ACCOUNT : "+this.getUPIAcc());
//        }
//    
    
    
    
    
}
