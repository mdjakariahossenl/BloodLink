package com.bloodlink.bloodlink_backend.service;

import com.bloodlink.bloodlink_backend.config.DatabaseConfig;
import com.bloodlink.bloodlink_backend.dto.LoginRequest;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.HashMap;
import java.util.Map;

public class LoginService {

    public Map<String, Object> login(LoginRequest request) {

        Map<String, Object> response = new HashMap<>();

        try {

            Connection con = DatabaseConfig.getConnection();

            String sql = "SELECT * FROM users WHERE email=? AND password=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, request.getEmail());
            ps.setString(2, request.getPassword());

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                response.put("success", true);

                response.put("userId", rs.getInt("id"));
                response.put("name", rs.getString("name"));
                response.put("email", rs.getString("email"));
                response.put("phone", rs.getString("phone"));
                response.put("role", rs.getString("role"));

            } else {

                response.put("success", false);
                response.put("message", "Invalid Email or Password");

            }

            rs.close();
            ps.close();
            con.close();

        } catch (Exception e) {

            e.printStackTrace();

            response.put("success", false);
            response.put("message", e.getMessage());

        }

        return response;

    }

}