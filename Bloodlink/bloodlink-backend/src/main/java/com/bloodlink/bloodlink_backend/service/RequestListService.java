package com.bloodlink.bloodlink_backend.service;

import com.bloodlink.bloodlink_backend.config.DatabaseConfig;

import java.sql.*;
import java.util.*;

public class RequestListService {

    public List<Map<String,Object>> getRequests(int donorId){

        List<Map<String,Object>> list=new ArrayList<>();

        try{

            Connection con= DatabaseConfig.getConnection();

            String sql=
                    "SELECT r.id,u.name,u.phone,r.status " +
                    "FROM requests r " +
                    "JOIN users u ON r.receiver_id=u.id " +
                    "WHERE r.donor_id=?";

            PreparedStatement ps=con.prepareStatement(sql);

            ps.setInt(1,donorId);

            ResultSet rs=ps.executeQuery();

            while(rs.next()){

                Map<String,Object> item=new HashMap<>();

                item.put("id",rs.getInt("id"));
                item.put("name",rs.getString("name"));
                item.put("phone",rs.getString("phone"));
                item.put("status",rs.getString("status"));

                list.add(item);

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