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
public class CreditCard{
    BankAccount bankAccount;
    private int CARD_NUMBER;
    private int CVV;
    private String ExpiryDate;
    private int minTrans;
    private int maxTrans;
    private boolean CCValidated;
    CreditCard(BankAccount acc,int cardNo,int cvv,String exp,int min,int max){
        this.bankAccount = acc;
        this.CARD_NUMBER =cardNo;
        this.CVV = cvv;
        this.ExpiryDate=exp;
        this.minTrans = min;
        this.maxTrans = max;
        
    }

    public BankAccount getAcc() {
        return this.bankAccount;
    }


    public BankAccount getBankAccount() {
        return bankAccount;
    }

    private int getCARD_NUMBER() {
        return CARD_NUMBER;
    }

    private int getCVV() {
        return CVV;
    }

    private String getExpiryDate() {
        return ExpiryDate;
    }

    public int getMaxTrans() {
        return maxTrans;
    }

    public int getMinTrans() {
        return minTrans;
    }
    public boolean getCCValidated(){
        return this.CCValidated;
    }
    
    
    
    
    
    
    
//    @Override
//    public void pay(int amt) {
//        int rem = this.getBankAccount().getBalance() - amt;
//        if(rem < 0 || rem < bankAccount.getMinBalance()){
//             System.out.println("FAILED : ");
//            System.out.println("Payment failed insuffient balance");
//        }else if(amt < minAmt){
//             System.out.println("FAILED : ");
//            System.out.println("A Minium amt of "+this.getMinAmt()+" must be taken");
//        }else{
//            System.out.println("SUCCIED : ");
//            System.out.println("Credit Card PAYMENTS");
//           this.getBankAccount().setBalance(rem);
//            System.out.println("CARD NO : "+this.getCARD_NUMBER());
//            System.out.println("VCC : "+this.getCVV());
//            System.out.println("EXPIRY DATE : "+this.getExpiryDate());
//            System.out.println("AMOUNT : "+amt);
//            System.out.println("REMAINING : "+this.getBankAccount().getBalance());
//            System.out.println("ACCOUNT NAME : "+this.getBankAccount().getName());
//        }
//    }

    public void setCCValidated(boolean CCValidated) {
        this.CCValidated = CCValidated;
    }
    
    private boolean validateUser(int cdNo,int cvv,String expiry){
        if(this.getCARD_NUMBER()==cdNo && this.getCVV() == cvv && this.getExpiryDate().equals(expiry)){
            System.out.println("USER VALIDATED SUCCESSFULLY");
            setCCValidated(true);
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
     
      public void pay(int amt){
        if(this.getCCValidated()){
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
         System.out.println("users CC account not yet verfied");
         Scanner sc = new Scanner(System.in);
         System.out.println("Entr yours CC no : ");
         int card_no = sc.nextInt();
         System.out.println("Enter yours cvv no : ");
         int cvv = sc.nextInt();
         sc.nextLine();
          System.out.println("Enter you expiry date : ");
          String date = sc.nextLine();
         return this.validateUser(card_no,cvv,date);
    }
    
    
    private void transaction(int amt){
        int rem = this.getBankAccount().getBalance() - amt;
        this.getBankAccount().setBalance(rem);
        System.out.println("TRANSACTION COMPLETED SECCSSFULLY");
        System.out.println("BALANCE : "+this.getBankAccount().getBalance());
    }
    
}

