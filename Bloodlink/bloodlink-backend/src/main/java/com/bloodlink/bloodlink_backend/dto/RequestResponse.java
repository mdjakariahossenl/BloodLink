package com.bloodlink.bloodlink_backend.dto;

public class RequestResponse {

    private int requestId;
    private int receiverId;

    private String name;
    private String bloodGroup;
    private String phone;
    private String district;
    private String status;

    public RequestResponse(int requestId,
                           int receiverId,
                           String name,
                           String bloodGroup,
                           String phone,
                           String district,
                           String status) {

        this.requestId = requestId;
        this.receiverId = receiverId;
        this.name = name;
        this.bloodGroup = bloodGroup;
        this.phone = phone;
        this.district = district;
        this.status = status;
    }

    public int getRequestId() {
        return requestId;
    }

    public int getReceiverId() {
        return receiverId;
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

    public String getStatus() {
        return status;
    }
}