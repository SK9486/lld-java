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
public class UPI extends PaymentMethodBase {

    private String UPIAcc;
    private String password;
    private boolean UPIValidated;

    UPI(BankAccount acc, int max, int min, String upi, String pass) {
        super(acc, min, max);
        this.UPIAcc = upi;
        this.password = pass;
        this.UPIValidated = false;
    }

    private String getUPIAcc() {
        return UPIAcc;
    }

    private boolean getUPIValudated() {
        return this.UPIValidated;
    }

    private void setUPIValidated(boolean UPIValidated) {
        this.UPIValidated = UPIValidated;
    }

//    VALIDATION
    private boolean validateUser(String user, String pass) {
        if (user.equals(this.UPIAcc) && pass.equals(this.password)) {
            System.out.println("USER VALIDATED SUCCESSFULLY");
            this.setUPIValidated(true);
            return true;
        }
        System.out.println("USER VALIDATION FAILED ");
        return false;
    }

//    PAYMENTS
//    public void pay(int amt) {
//        if (this.getUPIValudated()) {
//            if (this.validate(amt)) {
////                All vaidation done here procide with trans
//                transaction(amt);
//            } else {
//                System.out.println("PAYMENT FAILED FAILED");
//            }
//        } else {
//            boolean validated = false;
//            while (!validated) {
//                validated = this.inputedUserDatasAndValidate();
//            }
//            pay(amt);
//        }
//
//    }

    private boolean inputedUserDatasAndValidate() {
        System.out.println("users UPI account not yet verfied");
        Scanner sc = new Scanner(System.in);
        System.out.println("Entr yours UPI no : ");
        String user = sc.nextLine();
        System.out.println("Enter yours pin : ");
        String pass = sc.nextLine();
        return this.validateUser(user, pass);
    }

    @Override
    protected void transaction(int amt) {
        int rem = this.getBankAccount().getBalance() - amt;
        this.getBankAccount().setBalance(rem);
        System.out.println("TRANSACTION COMPLETED SECCSSFULLY");
        System.out.println("BALANCE : " + this.getBankAccount().getBalance());
    }

    @Override
    protected boolean authenticate() {
        boolean validated = false;
        while (!validated) {
            validated = inputedUserDatasAndValidate();
        }
        return true;
    }

//    @Override
//    private void pay(int amt) {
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
