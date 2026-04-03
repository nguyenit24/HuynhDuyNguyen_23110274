package com.kiemtra;

public class ReadyState implements State {
    @Override
    public void handle() {
        System.out.println("Machine state: READY");
    }
}

