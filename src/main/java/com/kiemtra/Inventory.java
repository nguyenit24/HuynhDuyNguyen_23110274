package com.kiemtra;

import java.util.ArrayList;
import java.util.List;

public class Inventory {
    private static final int LOW_STOCK_THRESHOLD = 2;

    private final List<InventoryItem> items = new ArrayList<>();
    private final List<Observer> observers = new ArrayList<>();

    public void addItem(Product product, int quantity) {
        items.add(new InventoryItem(product, quantity));
    }

    public List<InventoryItem> getItems() {
        return items;
    }

    public InventoryItem getItem(int id) {
        for (InventoryItem item : items) {
            if (item.getProduct().getId() == id) {
                return item;
            }
        }
        return null;
    }

    public void addObserver(Observer observer) {
        observers.add(observer);
    }

    public void notifyLowStock(InventoryItem item) {
        if (item.getQuantity() <= LOW_STOCK_THRESHOLD) {
            for (Observer observer : observers) {
                observer.update(item);
            }
        }
    }
}

