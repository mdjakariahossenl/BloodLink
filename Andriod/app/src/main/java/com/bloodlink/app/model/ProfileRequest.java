package com.bloodlink.app.model;

public class ProfileRequest {

    private int userId;
    private String name;
    private String phone;

    public ProfileRequest(int userId, String name, String phone) {
        this.userId = userId;
        this.name = name;
        this.phone = phone;
    }

    public int getUserId() {
        return userId;
    }

    public String getName() {
        return name;
    }

    public String getPhone() {
        return phone;
    }
}