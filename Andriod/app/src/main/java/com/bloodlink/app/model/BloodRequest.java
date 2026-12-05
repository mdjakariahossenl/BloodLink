package com.bloodlink.app.model;

public class BloodRequest {

    private int userId;
    private String bloodGroup;
    private String phone;
    private String district;
    private String address;
    private int available;

    public BloodRequest(int userId,
                        String bloodGroup,
                        String phone,
                        String district,
                        String address,
                        int available){

        this.userId=userId;
        this.bloodGroup=bloodGroup;
        this.phone=phone;
        this.district=district;
        this.address=address;
        this.available=available;

    }

}