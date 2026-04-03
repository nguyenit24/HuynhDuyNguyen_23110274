package com.kiemtra;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Inventory inventory = new Inventory();
        inventory.addObserver(new LowStockNotifier());

        inventory.addItem(new Product(1, "Coca Cola", 15_000), 3);
        inventory.addItem(new Product(2, "Pepsi", 14_000), 1);
        inventory.addItem(new Product(3, "Water", 10_000), 5);

        VendingMachine machine = new VendingMachine(inventory);
        Scanner scanner = new Scanner(System.in);

        boolean running = true;
        while (running) {
            System.out.println("\n===== MAY BAN NUOC =====");
            System.out.println("1. Hien thi danh sach do uong");
            System.out.println("2. Mua san pham");
            System.out.println("0. Thoat");

            int menuChoice = readInt(scanner, "Chon chuc nang: ");
            switch (menuChoice) {
                case 1:
                    machine.displayProducts();
                    break;
                case 2:
                    buyProductFlow(machine, scanner);
                    break;
                case 0:
                    running = false;
                    System.out.println("Tam biet!");
                    break;
                default:
                    System.out.println("Lua chon khong hop le.");
                    break;
            }
        }

        scanner.close();
    }

    private static void buyProductFlow(VendingMachine machine, Scanner scanner) {
        machine.displayProducts();
        int productId = readInt(scanner, "Nhap ma san pham: ");
        machine.selectProduct(productId);

        if (machine.getSelectedItem() == null) {
            return;
        }

        System.out.println("Chon hinh thuc thanh toan:");
        System.out.println("1. CashPayment");
        System.out.println("2. StudentCardPayment");
        System.out.println("3. EWalletPayment");

        int paymentChoice = readInt(scanner, "Nhap lua chon thanh toan: ");
        switch (paymentChoice) {
            case 1:
                machine.setPayment(new CashPayment());
                break;
            case 2:
                double cardBalance = readDouble(scanner, "Nhap so du the sinh vien: ");
                machine.setPayment(new StudentCardPayment(cardBalance));
                break;
            case 3:
                double walletBalance = readDouble(scanner, "Nhap so du vi dien tu: ");
                machine.setPayment(new EWalletPayment(walletBalance));
                break;
            default:
                System.out.println("Phuong thuc thanh toan khong hop le.");
                return;
        }

        machine.processPayment();
    }

    private static int readInt(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine();
            try {
                return Integer.parseInt(line.trim());
            } catch (NumberFormatException e) {
                System.out.println("Vui long nhap so nguyen hop le.");
            }
        }
    }

    private static double readDouble(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine();
            try {
                return Double.parseDouble(line.trim());
            } catch (NumberFormatException e) {
                System.out.println("Vui long nhap so hop le.");
            }
        }
    }
}