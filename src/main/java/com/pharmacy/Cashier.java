package com.pharmacy;

public class Cashier extends User {

    public Cashier(int userId, String username,
                   String passwordHash, String fullName) {

        super(userId, username, passwordHash, fullName);
    }

    @Override
    public String getRole() {
        return "CASHIER";
    }
}
