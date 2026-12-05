package com.bloodlink.bloodlink_backend.service;

import com.bloodlink.bloodlink_backend.config.DatabaseConfig;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.HashMap;
import java.util.Map;

import com.bloodlink.bloodlink_backend.dto.ChangePasswordRequest;
import com.bloodlink.bloodlink_backend.dto.LoginRequest;
import com.bloodlink.bloodlink_backend.dto.RegisterRequest;

public class UserService {

    public UserService(){

        createTables();

    }

    private void createTables(){

        try (Connection con = DatabaseConfig.getConnection();
             Statement stmt = con.createStatement()) {
            stmt.executeUpdate(
                    "CREATE TABLE IF NOT EXISTS users(" +
                            "id SERIAL PRIMARY KEY," +
                            "name TEXT," +
                            "email TEXT UNIQUE," +
                            "phone TEXT," +
                            "password TEXT," +
                            "role TEXT)"
            );
            stmt.executeUpdate(
                    "CREATE TABLE IF NOT EXISTS blood_info(" +
                            "id SERIAL PRIMARY KEY," +
                            "user_id INTEGER," +
                            "blood_group TEXT," +
                            "phone TEXT," +
                            "district TEXT," +
                            "address TEXT," +
                            "available INTEGER)"
            );
            stmt.executeUpdate(
                    "CREATE TABLE IF NOT EXISTS requests(" +
                            "id SERIAL PRIMARY KEY," +
                            "donor_id INTEGER," +
                            "receiver_id INTEGER," +
                            "status TEXT)"
            );
        } catch (SQLException e) {
            throw new IllegalStateException("Failed to initialize PostgreSQL tables", e);
        }
    }
    public boolean registerUser(RegisterRequest request) {

        try {

            Connection con = DatabaseConfig.getConnection();

            String sql =
                    "INSERT INTO users(name,email,phone,password,role) VALUES(?,?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, request.getName());
            ps.setString(2, request.getEmail());
            ps.setString(3, request.getPhone());
            ps.setString(4, request.getPassword());
            ps.setString(5, request.getRole());

            int row = ps.executeUpdate();

            ps.close();
            con.close();

            return row > 0;

        } catch (Exception e) {

            e.printStackTrace();

        }

        return false;

    }
    public Map<String, Object> loginUser(LoginRequest request) {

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

    public Map<String,Object> changePassword(ChangePasswordRequest request){

        Map<String,Object> map = new HashMap<>();

        try{

            Connection con = DatabaseConfig.getConnection();

            String check =
                    "SELECT * FROM users WHERE id=? AND password=?";

            PreparedStatement ps = con.prepareStatement(check);

            ps.setInt(1, request.getUserId());
            ps.setString(2, request.getOldPassword());

            ResultSet rs = ps.executeQuery();

            if(!rs.next()){

                map.put("success", false);
                map.put("message", "Old Password Incorrect");

                rs.close();
                ps.close();
                con.close();

                return map;
            }

            rs.close();
            ps.close();

            String update =
                    "UPDATE users SET password=? WHERE id=?";

            PreparedStatement ps2 = con.prepareStatement(update);

            ps2.setString(1, request.getNewPassword());
            ps2.setInt(2, request.getUserId());

            int row = ps2.executeUpdate();

            ps2.close();
            con.close();

            map.put("success", row > 0);

            if(row > 0){

                map.put("message","Password Changed Successfully");

            }

        }
        catch(Exception e){

            e.printStackTrace();

            map.put("success", false);
            map.put("message", e.getMessage());

        }

        return map;

    }

    public Map<String,Object> forgotPassword(String email,
                                         String password){

        Map<String,Object> map = new HashMap<>();

        try{

            Connection con = DatabaseConfig.getConnection();

            String sql =
                    "UPDATE users SET password=? WHERE email=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1,password);
            ps.setString(2,email);

            int row = ps.executeUpdate();

            ps.close();
            con.close();

            if(row>0){

                map.put("success",true);
                map.put("message","Password Updated");

            }else{

                map.put("success",false);
                map.put("message","Email Not Found");

            }

        }catch(Exception e){

            e.printStackTrace();

            map.put("success",false);
            map.put("message",e.getMessage());

        }

        return map;

    }

}