package com.kiemtra;

public class StudentCardPayment implements Payment {
    private double balance;

    public StudentCardPayment(double balance) {
        this.balance = balance;
    }

    @Override
    public boolean pay(double amount) {
        if (balance < amount) {
            System.out.println("Student card payment failed: insufficient balance.");
            return false;
        }
        balance -= amount;
        System.out.println("Student card payment accepted: " + amount);
        return true;
    }
}

