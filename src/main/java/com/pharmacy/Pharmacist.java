package com.pharmacy;

public class Pharmacist extends User {

    public Pharmacist(int userId, String username,
                      String passwordHash, String fullName) {

        super(userId, username, passwordHash, fullName);
    }

    @Override
    public String getRole() {
        return "PHARMACIST";
    }
}
