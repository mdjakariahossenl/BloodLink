package com.bloodlink.app.model;

import com.google.gson.annotations.SerializedName;

public class DonorModel {

    private int userId;

    private String name;
    private String bloodGroup;
    private String phone;
    private String district;
    private String address;

    public DonorModel() {
    }

    public DonorModel(int userId,
                      String name,
                      String bloodGroup,
                      String phone,
                      String district,
                      String address) {

        this.userId = userId;
        this.name = name;
        this.bloodGroup = bloodGroup;
        this.phone = phone;
        this.district = district;
        this.address = address;
    }

    public int getUserId() {
        return userId;
    }

    public String getName() {
        return name;
    }

    public String getBloodGroup() {
        return bloodGroup;
    }

    public String getPhone() {
        return phone;
    }

    public String getDistrict() {
        return district;
    }

    public String getAddress() {
        return address;
    }
}