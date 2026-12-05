package com.bloodlink.bloodlink_backend.service;

import com.bloodlink.bloodlink_backend.config.DatabaseConfig;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.HashMap;
import java.util.Map;

public class ReceiverDashboardService {

    public Map<String, Object> dashboard(int userId) {

        Map<String, Object> map = new HashMap<>();

        try {

            Connection con = DatabaseConfig.getConnection();

            // ===========================
            // Receiver Name
            // ===========================

            String sql1 =
                    "SELECT name FROM users WHERE id=?";

            PreparedStatement ps1 = con.prepareStatement(sql1);
            ps1.setInt(1, userId);

            ResultSet rs1 = ps1.executeQuery();

            if (rs1.next()) {

                map.put("name", rs1.getString("name"));

            }

            rs1.close();
            ps1.close();

            // ===========================
            // Total Available Donors
            // ===========================

            String sql2 =
                    "SELECT COUNT(*) FROM blood_info WHERE available=1";

            PreparedStatement ps2 = con.prepareStatement(sql2);

            ResultSet rs2 = ps2.executeQuery();

            if (rs2.next()) {

                map.put("totalDonor", rs2.getInt(1));

            }

            // ===========================
            // Pending
            // ===========================

            String sqlPending =
                    "SELECT COUNT(*) FROM requests " +
                    "WHERE receiver_id=? AND status='Pending'";

            PreparedStatement psPending =
                    con.prepareStatement(sqlPending);

            psPending.setInt(1, userId);

            ResultSet rsPending = psPending.executeQuery();

            if(rsPending.next()){

                map.put("pending", rsPending.getInt(1));

            }

            rsPending.close();
            psPending.close();

            rs2.close();
            ps2.close();

            // ===========================
            // My Requests
            // ===========================

            String sql3 =
                    "SELECT COUNT(*) FROM requests WHERE receiver_id=?";

            PreparedStatement ps3 = con.prepareStatement(sql3);

            ps3.setInt(1, userId);

            ResultSet rs3 = ps3.executeQuery();

            if (rs3.next()) {

                map.put("request", rs3.getInt(1));

            }

            rs3.close();
            ps3.close();

            // ===========================
            // Accepted
            // ===========================

            String sql4 =
                    "SELECT COUNT(*) FROM requests " +
                    "WHERE receiver_id=? AND status='Accepted'";

            PreparedStatement ps4 = con.prepareStatement(sql4);

            ps4.setInt(1, userId);

            ResultSet rs4 = ps4.executeQuery();

            if (rs4.next()) {

                map.put("accepted", rs4.getInt(1));

            }

            rs4.close();
            ps4.close();

            // ===========================
            // Rejected
            // ===========================

            String sql5 =
                    "SELECT COUNT(*) FROM requests " +
                    "WHERE receiver_id=? AND status='Rejected'";

            PreparedStatement ps5 = con.prepareStatement(sql5);

            ps5.setInt(1, userId);

            ResultSet rs5 = ps5.executeQuery();

            if (rs5.next()) {

                map.put("rejected", rs5.getInt(1));

            }

            rs5.close();
            ps5.close();

            con.close();

            map.put("success", true);

        }

        catch (Exception e) {

            e.printStackTrace();

            map.put("success", false);

        }

        return map;

    }

}