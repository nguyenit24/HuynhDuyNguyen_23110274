package com.kiemtra;

public class ProcessingPaymentState implements State {
    @Override
    public void handle() {
        System.out.println("Machine state: PROCESSING_PAYMENT");
    }
}

