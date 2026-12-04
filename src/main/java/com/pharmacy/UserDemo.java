package com.pharmacy;

public class UserDemo {

    public static void main(String[] args) {

        User admin = new Admin(
            1, "admin01", "demoHash1", "System Admin"
        );

        User pharmacist = new Pharmacist(
            2, "pharmacist01", "demoHash2", "Pharmacy Staff"
        );

        User cashier = new Cashier(
            3, "cashier01", "demoHash3", "Cashier Staff"
        );

        displayUser(admin);
        displayUser(pharmacist);
        displayUser(cashier);
    }

    public static void displayUser(User user) {
        System.out.println("----------------------");
        System.out.println("Name: " + user.getFullName());
        System.out.println("Username: " + user.getUsername());
        System.out.println("Role: " + user.getRole());
    }
}
