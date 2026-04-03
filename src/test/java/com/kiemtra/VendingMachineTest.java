package com.kiemtra;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

class VendingMachineTest {

    @Test
    void shouldDispenseAndDecreaseStock() {
        Inventory inventory = new Inventory();
        Product cola = new Product(1, "Cola", 10_000);
        inventory.addItem(cola, 3);

        VendingMachine machine = new VendingMachine(inventory);
        machine.setPayment(new CashPayment());

        machine.selectProduct(1);
        machine.processPayment();

        assertEquals(2, inventory.getItem(1).getQuantity());
        assertNull(machine.getSelectedItem());
        assertTrue(machine.getState() instanceof ReadyState);
    }

    @Test
    void shouldGoOutOfStockWhenSelectingUnavailableProduct() {
        Inventory inventory = new Inventory();
        inventory.addItem(new Product(1, "Pepsi", 9_000), 0);

        VendingMachine machine = new VendingMachine(inventory);
        machine.selectProduct(1);

        assertTrue(machine.getState() instanceof OutOfStockState);
        assertNull(machine.getSelectedItem());
    }

    @Test
    void shouldKeepStockWhenPaymentFails() {
        Inventory inventory = new Inventory();
        inventory.addItem(new Product(1, "Water", 8_000), 2);

        VendingMachine machine = new VendingMachine(inventory);
        machine.setPayment(amount -> false);

        machine.selectProduct(1);
        machine.processPayment();

        assertEquals(2, inventory.getItem(1).getQuantity());
        assertFalse(machine.getState() instanceof OutOfStockState);
    }
}

