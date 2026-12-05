package com.bloodlink.app.model;

public class RequestHistoryModel {

    private int requestId;
    private int receiverId;

    private String name;
    private String bloodGroup;
    private String phone;
    private String district;
    private String status;

    // Required for Gson
    public RequestHistoryModel() {
    }

    public RequestHistoryModel(int requestId,
                               String name,
                               String bloodGroup,
                               String phone,
                               String district,
                               String status) {

        this.requestId = requestId;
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