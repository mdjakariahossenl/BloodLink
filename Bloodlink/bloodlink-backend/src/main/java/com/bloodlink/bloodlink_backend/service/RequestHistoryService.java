package com.bloodlink.bloodlink_backend.service;

import com.bloodlink.bloodlink_backend.config.DatabaseConfig;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.*;

public class RequestHistoryService {

    public List<Map<String,Object>> getHistory(int receiverId){

        List<Map<String,Object>> list=new ArrayList<>();

        try{

            Connection con=DatabaseConfig.getConnection();

            String sql=

                    "SELECT r.id,u.name,b.blood_group,b.phone,b.district,r.status " +
                    "FROM requests r " +
                    "JOIN users u ON r.donor_id=u.id " +
                    "JOIN blood_info b ON b.user_id=u.id " +
                    "WHERE r.receiver_id=?";

            PreparedStatement ps=con.prepareStatement(sql);

            ps.setInt(1,receiverId);

            ResultSet rs=ps.executeQuery();

            while(rs.next()){

                Map<String,Object> map=new HashMap<>();

                map.put("id",rs.getInt("id"));
                map.put("name",rs.getString("name"));
                map.put("bloodGroup",rs.getString("blood_group"));
                map.put("phone",rs.getString("phone"));
                map.put("district",rs.getString("district"));
                map.put("status",rs.getString("status"));

                list.add(map);

            }

            rs.close();
            ps.close();
            con.close();

        }catch(Exception e){

            e.printStackTrace();

        }

        return list;

    }

}