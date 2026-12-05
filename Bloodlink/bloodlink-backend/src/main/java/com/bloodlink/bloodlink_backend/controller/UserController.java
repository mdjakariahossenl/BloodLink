package com.bloodlink.bloodlink_backend.controller;

import com.bloodlink.bloodlink_backend.dto.ChangePasswordRequest;
import com.bloodlink.bloodlink_backend.dto.LoginRequest;
import com.bloodlink.bloodlink_backend.dto.RegisterRequest;
import com.bloodlink.bloodlink_backend.service.UserService;
import org.springframework.web.bind.annotation.*;
import com.bloodlink.bloodlink_backend.dto.ChangePasswordRequest;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api")
@CrossOrigin("*")
public class UserController {

    private final UserService userService = new UserService();

    @PostMapping("/register")
    public Map<String, Object> register(@RequestBody RegisterRequest request) {

        Map<String, Object> response = new HashMap<>();

        boolean success = userService.registerUser(request);

        if (success) {
            response.put("success", true);
            response.put("message", "Registration Successful");
        } else {
            response.put("success", false);
            response.put("message", "Registration Failed");
        }

        return response;
    }

    @PostMapping("/login")
    public Map<String, Object> login(@RequestBody LoginRequest request) {

        return userService.loginUser(request);

    }
    @PostMapping("/changePassword")
    public Map<String,Object> changePassword(
            @RequestBody ChangePasswordRequest request){

        return userService.changePassword(request);

    }
    @PostMapping("/forgot-password")
    public Map<String,Object> forgotPassword(

            @RequestParam String email,
            @RequestParam String password){

        return userService.forgotPassword(email,password);

}

}