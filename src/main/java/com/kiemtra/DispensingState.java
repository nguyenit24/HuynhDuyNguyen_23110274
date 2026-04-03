package com.kiemtra;

public class DispensingState implements State {
    @Override
    public void handle() {
        System.out.println("Machine state: DISPENSING");
    }
}

