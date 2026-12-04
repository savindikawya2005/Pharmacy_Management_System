package com.pharmacy;

public abstract class User {

    private int userId;
    private String username;
    private String passwordHash;
    private String fullName;

    public User(int userId, String username,
                String passwordHash, String fullName) {

        this.userId = userId;
        this.username = username;
        this.passwordHash = passwordHash;
        this.fullName = fullName;
    }

    public int getUserId() {
        return userId;
    }

    public String getUsername() {
        return username;
    }

    public String getPasswordHash() {
        return passwordHash;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public abstract String getRole();
}
