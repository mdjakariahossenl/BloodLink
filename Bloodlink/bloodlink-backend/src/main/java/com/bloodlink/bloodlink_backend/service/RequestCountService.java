package com.bloodlink.bloodlink_backend.service;

import com.bloodlink.bloodlink_backend.config.DatabaseConfig;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.HashMap;
import java.util.Map;

public class RequestCountService {

    public Map<String,Object> count(int donorId){

        Map<String,Object> map=new HashMap<>();

        try{

            Connection con=DatabaseConfig.getConnection();

            String sql=
                    "SELECT COUNT(*) total FROM requests " +
                    "WHERE donor_id=? AND status='Pending'";

            PreparedStatement ps=con.prepareStatement(sql);

            ps.setInt(1,donorId);

            ResultSet rs=ps.executeQuery();

            if(rs.next()){

                map.put("success",true);
                map.put("count",rs.getInt("total"));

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