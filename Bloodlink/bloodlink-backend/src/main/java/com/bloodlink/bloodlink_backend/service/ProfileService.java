package com.bloodlink.bloodlink_backend.service;

import com.bloodlink.bloodlink_backend.config.DatabaseConfig;
import com.bloodlink.bloodlink_backend.dto.ProfileRequest;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.HashMap;
import java.util.Map;

public class ProfileService {

    public Map<String,Object> update(ProfileRequest request){

        Map<String,Object> map=new HashMap<>();

        try{

            Connection con= DatabaseConfig.getConnection();

            String sql=

                    "UPDATE users SET name=?,phone=? WHERE id=?";

            PreparedStatement ps=con.prepareStatement(sql);

            ps.setString(1,request.getName());
            ps.setString(2,request.getPhone());
            ps.setInt(3,request.getUserId());

            int row=ps.executeUpdate();

            ps.close();
            con.close();

            map.put("success",row>0);

        }catch(Exception e){

            e.printStackTrace();

            map.put("success",false);

        }

        return map;

    }

}