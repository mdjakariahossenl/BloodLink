package com.bloodlink.bloodlink_backend.dto;

public class ProfileRequest {

    private int userId;
    private String name;
    private String phone;

    public ProfileRequest(){}

    public ProfileRequest(int userId,String name,String phone){

        this.userId=userId;
        this.name=name;
        this.phone=phone;

    }

    public int getUserId(){
        return userId;
    }

    public void setUserId(int userId){
        this.userId=userId;
    }

    public String getName(){
        return name;
    }

    public void setName(String name){
        this.name=name;
    }

    public String getPhone(){
        return phone;
    }

    public void setPhone(String phone){
        this.phone=phone;
    }

}