package com.kiemtra;

public class LowStockNotifier implements Observer {
    @Override
    public void update(InventoryItem item) {
        System.out.println("Low stock alert: " + item.getProduct().getName() + " has only " + item.getQuantity() + " item(s) left.");
    }
}

