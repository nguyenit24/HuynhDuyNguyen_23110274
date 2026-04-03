package com.kiemtra;

public class CashPayment implements Payment {
    @Override
    public boolean pay(double amount) {
        System.out.println("Cash payment accepted: " + amount);
        return true;
    }
}

