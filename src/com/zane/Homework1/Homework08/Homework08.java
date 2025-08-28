package com.zane.Homework1.Homework08;

public class Homework08 {
    public static void main(String[] args) {
//        CheckingAccount checkingAccount = new CheckingAccount(10000);
//        checkingAccount.deposit(10);
//        System.out.println(checkingAccount.getBalance());
//
        SavingsAccount savingsAccount = new SavingsAccount(10000);
        savingsAccount.deposit(100);
        savingsAccount.deposit(100);
        savingsAccount.deposit(100);
        System.out.println(savingsAccount.getBalance());//10300
        savingsAccount.deposit(100);
        System.out.println(savingsAccount.getBalance());//10399
        savingsAccount.earnMonthlyInterest();//10399 + 103.99 = 10502.99
        savingsAccount.deposit(100);// 10602.99
        System.out.println(savingsAccount.getBalance());
    }
}
