package com.bloodlink.app.model;

public class ChangePasswordRequest {

    private int userId;
    private String oldPassword;
    private String newPassword;

    public ChangePasswordRequest(int userId,
                                 String oldPassword,
                                 String newPassword){

        this.userId = userId;
        this.oldPassword = oldPassword;
        this.newPassword = newPassword;

    }

    public int getUserId() {
        return userId;
    }

    public String getOldPassword() {
        return oldPassword;
    }

    public String getNewPassword() {
        return newPassword;
    }
}