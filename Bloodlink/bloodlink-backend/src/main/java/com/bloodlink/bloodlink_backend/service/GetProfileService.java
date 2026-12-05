package com.bloodlink.bloodlink_backend.service;

import com.bloodlink.bloodlink_backend.config.DatabaseConfig;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.HashMap;
import java.util.Map;

public class GetProfileService {

    public Map<String,Object> getProfile(int userId){

        Map<String,Object> map=new HashMap<>();

        try{

            Connection con=DatabaseConfig.getConnection();

            String sql=

                    "SELECT u.name,u.email,u.phone," +
                    "b.blood_group,b.district,b.address " +
                    "FROM users u " +
                    "LEFT JOIN blood_info b ON u.id=b.user_id " +
                    "WHERE u.id=?";

            PreparedStatement ps=con.prepareStatement(sql);

            ps.setInt(1,userId);

            ResultSet rs=ps.executeQuery();

            if(rs.next()){

                map.put("success",true);

                map.put("name",rs.getString("name"));
                map.put("email",rs.getString("email"));
                map.put("phone",rs.getString("phone"));

                map.put("bloodGroup",rs.getString("blood_group"));
                map.put("district",rs.getString("district"));
                map.put("address",rs.getString("address"));

            }else{

                map.put("success",false);

            }

            rs.close();
            ps.close();
            con.close();

        }catch(Exception e){

            e.printStackTrace();

            map.put("success",false);

        }

        return map;

    }

}