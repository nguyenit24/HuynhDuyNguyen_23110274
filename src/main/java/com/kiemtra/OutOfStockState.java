package com.kiemtra;

public class OutOfStockState implements State {
    @Override
    public void handle() {
        System.out.println("Machine state: OUT_OF_STOCK");
    }
}

