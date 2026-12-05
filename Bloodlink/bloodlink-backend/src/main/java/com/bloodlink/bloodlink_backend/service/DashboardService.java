package com.bloodlink.bloodlink_backend.service;

import com.bloodlink.bloodlink_backend.config.DatabaseConfig;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.HashMap;
import java.util.Map;

public class DashboardService {

    public Map<String,Object> getDonorDashboard(int userId){

        Map<String,Object> map=new HashMap<>();

        try{

            Connection con= DatabaseConfig.getConnection();

            // Welcome Name
            PreparedStatement ps1=con.prepareStatement(
                    "SELECT name FROM users WHERE id=?");

            ps1.setInt(1,userId);

            ResultSet rs1=ps1.executeQuery();

            if(rs1.next()){

                map.put("name",rs1.getString("name"));

            }

            rs1.close();
            ps1.close();

            // Total Donor
            PreparedStatement ps2=con.prepareStatement(
                    "SELECT COUNT(*) total FROM users WHERE role='Donor'");

            ResultSet rs2=ps2.executeQuery();

            if(rs2.next()){

                map.put("totalDonor",rs2.getInt("total"));

            }

            rs2.close();
            ps2.close();

            // Pending
            PreparedStatement ps3=con.prepareStatement(
                    "SELECT COUNT(*) total FROM requests WHERE donor_id=? AND status='Pending'");

            ps3.setInt(1,userId);

            ResultSet rs3=ps3.executeQuery();

            if(rs3.next()){

                map.put("pending",rs3.getInt("total"));

            }

            rs3.close();
            ps3.close();

            // Accepted
            PreparedStatement ps4=con.prepareStatement(
                    "SELECT COUNT(*) total FROM requests WHERE donor_id=? AND status='Accepted'");

            ps4.setInt(1,userId);

            ResultSet rs4=ps4.executeQuery();

            if(rs4.next()){

                map.put("accepted",rs4.getInt("total"));

            }

            rs4.close();
            ps4.close();

            // Rejected
            PreparedStatement ps5=con.prepareStatement(
                    "SELECT COUNT(*) total FROM requests WHERE donor_id=? AND status='Rejected'");

            ps5.setInt(1,userId);

            ResultSet rs5=ps5.executeQuery();

            if(rs5.next()){

                map.put("rejected",rs5.getInt("total"));

            }

            rs5.close();
            ps5.close();

            con.close();

            map.put("success",true);

        }

        catch(Exception e){

            e.printStackTrace();

            map.put("success",false);

        }

        return map;

    }

}