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
public class CreditCard extends PaymentMethodBase{
    private int CARD_NUMBER;
    private int CVV;
    private String ExpiryDate;
    private boolean CCValidated;
    CreditCard(BankAccount acc,int cardNo,int cvv,String exp,int min,int max){
        super(acc,min,max);
        this.CARD_NUMBER =cardNo;
        this.CVV = cvv;
        this.ExpiryDate=exp;
        this.CCValidated = false;
        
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

    private boolean getCCValidated(){
        return this.CCValidated;
    }
    
    
    
    
    
    
    
//    @Override
//    private void pay(int amt) {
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

    private void setCCValidated(boolean CCValidated) {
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
    
//      public void pay(int amt){
//        if(this.getCCValidated()){
//            if(this.validate(amt)){
////                All vaidation done here procide with trans
//                  transaction(amt);
//            }else{
//                System.out.println("PAYMENT FAILED FAILED");
//            }
//        }else{
//            boolean validated = false;
//            while(!validated){
//                validated = this.inputedUserDatasAndValidate();
//            }
//            pay(amt);
//        }
//       
//    }
      private boolean inputedUserDatasAndValidate(){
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
    
    @Override
    protected void transaction(int amt){
        int rem = this.getBankAccount().getBalance() - amt;
        this.getBankAccount().setBalance(rem);
        System.out.println("TRANSACTION COMPLETED SECCSSFULLY");
        System.out.println("BALANCE : "+this.getBankAccount().getBalance());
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

