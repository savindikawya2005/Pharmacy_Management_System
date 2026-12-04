package com.pharmacy;

public class Admin extends User {

    public Admin(int userId, String username,
                 String passwordHash, String fullName) {

        super(userId, username, passwordHash, fullName);
    }

    @Override
    public String getRole() {
        return "ADMIN";
    }
}
