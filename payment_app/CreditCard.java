///*
// * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
// * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
// */
//package com.mycompany.payment_app;
//
///**
// *
// * @author sk-creations
// */
//public class CreditCard implements paymentMethods{
//    BankAccount bankAccount;
//    private int CARD_NUMBER;
//    private int CVV;
//    private String ExpiryDate;
//    private int minAmt;
//    CreditCard(BankAccount acc,int cardNo,int cvv,String exp,int min){
//        this.bankAccount = acc;
//        this.CARD_NUMBER =cardNo;
//        this.CVV = cvv;
//        this.ExpiryDate=exp;
//        this.minAmt=min;
//    }
//
//    public BankAccount getAcc() {
//        return acc;
//    }
//
//    public int getCARD_NUMBER() {
//        return CARD_NUMBER;
//    }
//
//    public int getCVV() {
//        return CVV;
//    }
//
//    public String getExpiryDate() {
//        return ExpiryDate;
//    }
//
//    public int getMinAmt() {
//        return minAmt;
//    }
//
//    public BankAccount getBankAccount() {
//        return bankAccount;
//    }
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
//    
//}
//
