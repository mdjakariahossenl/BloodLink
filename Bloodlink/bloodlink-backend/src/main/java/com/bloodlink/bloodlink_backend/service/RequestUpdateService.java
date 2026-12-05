package com.bloodlink.bloodlink_backend.service;

import com.bloodlink.bloodlink_backend.config.DatabaseConfig;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.HashMap;
import java.util.Map;

public class RequestUpdateService {

    public Map<String,Object> update(int requestId,String status){

        Map<String,Object> map=new HashMap<>();

        try{

            Connection con= DatabaseConfig.getConnection();

            String sql=
                    "UPDATE requests SET status=? WHERE id=?";

            PreparedStatement ps=con.prepareStatement(sql);

            ps.setString(1,status);
            ps.setInt(2,requestId);

            int row=ps.executeUpdate();

            ps.close();
            con.close();

            map.put("success",row>0);

        }catch(Exception e){

            e.printStackTrace();

            map.put("success",false);
            map.put("message",e.getMessage());

        }

        return map;

    }

}