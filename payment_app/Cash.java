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
//public class Cash{
//    BankAccount bankAccount;
//    private int availabeAmt;
//
//    public Cash(BankAccount bankAccount, int availabeAmt) {
//        this.bankAccount = bankAccount;
//        this.availabeAmt = availabeAmt;
//    }
//
//    public BankAccount getBankAccount() {
//        return bankAccount;
//    }
//    
////    @Override
////    public void pay(int amt){
////       int rem = this.getBankAccount().getBalance() - amt;
////        if(amt > availabeAmt){
////             System.out.println("FAILED : ");
////            System.out.println("READY CASH IS AVILABE FOR THIS AMT : "+amt);
////        }else if(amt % 500 != 0 || amt % 100 != 0){
////             System.out.println("FAILED : ");
////            System.out.println("Amount must be in mutiples of 100 and 500 notes");
////        }else if(rem < 0){
////             System.out.println("FAILED : ");
////            System.out.println("InSuffient amt in the account");
////        }
////        else{
////            System.out.println("SUCCIED : ");
////            System.out.println("CASH : ");
////            System.out.println("ACCOUNT NAME : "+this.getBankAccount().getName());
////            System.out.println("AMOUNT : "+amt);
////            this.getBankAccount().setBalance(rem);
////            System.out.println("BALANCE : "+this.getBankAccount().getBalance());
////        }
////    }
//    
//    
//    
//    
//    
//}
