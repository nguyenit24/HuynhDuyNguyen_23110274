package com.kiemtra;

public class VendingMachine {
    private final Inventory inventory;
    private Payment payment;
    private State state;
    private InventoryItem selectedItem;

    public VendingMachine(Inventory inventory) {
        this.inventory = inventory;
        this.state = new ReadyState();
        this.payment = new CashPayment();
    }

    public void displayProducts() {
        System.out.println("===== AVAILABLE DRINKS =====");
        for (InventoryItem item : inventory.getItems()) {
            Product p = item.getProduct();
            System.out.println(
                p.getId() + " - " + p.getName()
                    + " | Price: " + p.getPrice()
                    + " | Stock: " + item.getQuantity()
            );
        }
        System.out.println("============================");
    }

    public void selectProduct(int id) {
        InventoryItem item = inventory.getItem(id);
        if (item == null || !item.isAvailable()) {
            setState(new OutOfStockState());
            state.handle();
            selectedItem = null;
            System.out.println("Selected product is not available.");
            return;
        }

        selectedItem = item;
        setState(new ReadyState());
        state.handle();
        System.out.println("Selected: " + item.getProduct().getName());
    }

    public void processPayment() {
        if (selectedItem == null) {
            System.out.println("No product selected.");
            return;
        }

        setState(new ProcessingPaymentState());
        state.handle();

        boolean ok = payment.pay(selectedItem.getProduct().getPrice());
        if (!ok) {
            System.out.println("Payment failed. Transaction canceled.");
            setState(new ReadyState());
            state.handle();
            return;
        }

        dispense();
    }

    public void dispense() {
        if (selectedItem == null) {
            System.out.println("No product selected for dispensing.");
            return;
        }

        if (!selectedItem.isAvailable()) {
            setState(new OutOfStockState());
            state.handle();
            System.out.println("Product went out of stock.");
            return;
        }

        setState(new DispensingState());
        state.handle();

        selectedItem.decrease();
        System.out.println("Dispensed: " + selectedItem.getProduct().getName());
        inventory.notifyLowStock(selectedItem);

        selectedItem = null;
        setState(new ReadyState());
        state.handle();
    }

    public void setPayment(Payment payment) {
        this.payment = payment;
    }

    public void setState(State state) {
        this.state = state;
    }

    public Inventory getInventory() {
        return inventory;
    }

    public State getState() {
        return state;
    }

    public InventoryItem getSelectedItem() {
        return selectedItem;
    }
}

