package com.s23010260.agrilink2;

public class User {

    int id;
    String name;
    String email;
    String role; // "buyer" or "farmer"

    public User(int id, String email, String role) {
        this.id = id;
        this.email = email;
        this.role = role;
    }

    public int getId() {
        return id;
    }

    public String getEmail() {
        return email;
    }

    public String getRole() {
        return role;
    }
}