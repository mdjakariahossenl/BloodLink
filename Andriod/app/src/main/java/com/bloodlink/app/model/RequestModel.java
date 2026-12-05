package com.bloodlink.app.model;

public class RequestModel {

    private int requestId;
    private int receiverId;

    private String name;
    private String bloodGroup;
    private String phone;
    private String status;

    // Empty Constructor (Retrofit/Gson)
    public RequestModel() {
    }

    public RequestModel(int requestId,
                        int receiverId,
                        String name,
                        String bloodGroup,
                        String phone,
                        String status) {

        this.requestId = requestId;
        this.receiverId = receiverId;
        this.name = name;
        this.bloodGroup = bloodGroup;
        this.phone = phone;
        this.status = status;
    }

    public int getRequestId() {
        return requestId;
    }

    public void setRequestId(int requestId) {
        this.requestId = requestId;
    }

    public int getReceiverId() {
        return receiverId;
    }

    public void setReceiverId(int receiverId) {
        this.receiverId = receiverId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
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

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

}