package com.kiemtra;

public class EWalletPayment implements Payment {
    private double balance;

    public EWalletPayment(double balance) {
        this.balance = balance;
    }

    @Override
    public boolean pay(double amount) {
        if (balance < amount) {
            System.out.println("E-wallet payment failed: insufficient balance.");
            return false;
        }
        balance -= amount;
        System.out.println("E-wallet payment accepted: " + amount);
        return true;
    }
}

