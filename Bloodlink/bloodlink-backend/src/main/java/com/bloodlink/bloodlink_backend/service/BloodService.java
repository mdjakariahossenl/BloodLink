package com.bloodlink.bloodlink_backend.service;

import com.bloodlink.bloodlink_backend.config.DatabaseConfig;
import com.bloodlink.bloodlink_backend.dto.BloodRequest;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.HashMap;
import java.util.Map;

public class BloodService {

    public Map<String,Object> saveBlood(BloodRequest request){

        Map<String,Object> response=new HashMap<>();

        try{

            Connection con=DatabaseConfig.getConnection();

            // Check Exists
            String checkSql="SELECT * FROM blood_info WHERE user_id=?";

            PreparedStatement check=con.prepareStatement(checkSql);

            check.setInt(1,request.getUserId());

            ResultSet rs=check.executeQuery();

            if(rs.next()){

                String updateSql=
                        "UPDATE blood_info SET blood_group=?,phone=?,district=?,address=?,available=? WHERE user_id=?";

                PreparedStatement ps=con.prepareStatement(updateSql);

                ps.setString(1,request.getBloodGroup());
                ps.setString(2,request.getPhone());
                ps.setString(3,request.getDistrict());
                ps.setString(4,request.getAddress());
                ps.setInt(5,request.getAvailable());
                ps.setInt(6,request.getUserId());

                ps.executeUpdate();

                ps.close();

            }else{

                String insertSql=
                        "INSERT INTO blood_info(user_id,blood_group,phone,district,address,available) VALUES(?,?,?,?,?,?)";

                PreparedStatement ps=con.prepareStatement(insertSql);

                ps.setInt(1,request.getUserId());
                ps.setString(2,request.getBloodGroup());
                ps.setString(3,request.getPhone());
                ps.setString(4,request.getDistrict());
                ps.setString(5,request.getAddress());
                ps.setInt(6,request.getAvailable());

                ps.executeUpdate();

                ps.close();

            }

            rs.close();
            check.close();
            con.close();

            response.put("success",true);

        }catch(Exception e){

            e.printStackTrace();

            response.put("success",false);
            response.put("message",e.getMessage());

        }

        return response;

    }

    public Map<String,Object> getBlood(int userId){

        Map<String,Object> response=new HashMap<>();

        try{

            Connection con=DatabaseConfig.getConnection();

            String sql="SELECT * FROM blood_info WHERE user_id=?";

            PreparedStatement ps=con.prepareStatement(sql);

            ps.setInt(1,userId);

            ResultSet rs=ps.executeQuery();

            if(rs.next()){

                response.put("success",true);

                response.put("bloodGroup",rs.getString("blood_group"));
                response.put("phone",rs.getString("phone"));
                response.put("district",rs.getString("district"));
                response.put("address",rs.getString("address"));
                response.put("available",rs.getInt("available"));

            }else{

                response.put("success",false);

            }

            rs.close();
            ps.close();
            con.close();

        }catch(Exception e){

            e.printStackTrace();

            response.put("success",false);
            response.put("message",e.getMessage());

        }

        return response;

    }
    public Map<String,Object> updateAvailability(int userId,int available){

        Map<String,Object> map=new HashMap<>();

        try{

            Connection con=DatabaseConfig.getConnection();

            String sql=
                    "UPDATE blood_info SET available=? WHERE user_id=?";

            PreparedStatement ps=con.prepareStatement(sql);

            ps.setInt(1,available);
            ps.setInt(2,userId);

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