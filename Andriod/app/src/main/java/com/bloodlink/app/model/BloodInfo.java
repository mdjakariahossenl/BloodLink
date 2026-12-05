package com.bloodlink.app.model;

public class BloodInfo {

    private int id;

    private int userId;

    private String bloodGroup;

    private String phone;

    private String district;

    private String address;

    private boolean available;

    public BloodInfo() {

    }

    public BloodInfo(int id, int userId, String bloodGroup,
                     String phone, String district,
                     String address, boolean available) {

        this.id = id;
        this.userId = userId;
        this.bloodGroup = bloodGroup;
        this.phone = phone;
        this.district = district;
        this.address = address;
        this.available = available;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public String getBloodGroup() {
        return bloodGroup;
    }

    public void setBloodGroup(String bloodGroup) {
        this.bloodGroup = bloodGroup;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getDistrict() {
        return district;
    }

    public void setDistrict(String district) {
        this.district = district;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }
}