package com.bloodlink.bloodlink_backend.service;

import com.bloodlink.bloodlink_backend.config.DatabaseConfig;
import com.bloodlink.bloodlink_backend.dto.RequestResponse;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class RequestService {

    // ==========================
    // SEND REQUEST
    // ==========================
    public Map<String, Object> send(int receiverId, int donorId) {

        Map<String, Object> response = new HashMap<>();

        try {

            Connection con = DatabaseConfig.getConnection();

            // Duplicate request check
            String checkSql =
                    "SELECT id FROM requests WHERE donor_id=? AND receiver_id=? AND status='Pending'";

            PreparedStatement check = con.prepareStatement(checkSql);
            check.setInt(1, donorId);
            check.setInt(2, receiverId);

            ResultSet rs = check.executeQuery();

            if (rs.next()) {

                response.put("success", false);
                response.put("message", "Request Already Sent");

                rs.close();
                check.close();
                con.close();

                return response;
            }

            rs.close();
            check.close();

            String sql =
                    "INSERT INTO requests(donor_id,receiver_id,status) VALUES(?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, donorId);
            ps.setInt(2, receiverId);
            ps.setString(3, "Pending");

            int row = ps.executeUpdate();

            ps.close();
            con.close();

            response.put("success", row > 0);

        } catch (Exception e) {

            e.printStackTrace();

            response.put("success", false);

        }

        return response;
    }

    // ==========================
    // GET DONOR REQUESTS
    // ==========================
    public List<RequestResponse> getDonorRequests(int donorId) {

        List<RequestResponse> list = new ArrayList<>();

        try {

            Connection con = DatabaseConfig.getConnection();

            String sql =
                    "SELECT " +
                    "r.id, " +
                    "u.id, " +
                    "u.name, " +
                    "b.blood_group, " +
                    "u.phone, " +
                    "b.district, " +
                    "r.status " +
                    "FROM requests r " +
                    "INNER JOIN users u ON r.receiver_id = u.id " +
                    "INNER JOIN blood_info b ON u.id = b.user_id " +
                    "WHERE r.donor_id = ?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, donorId);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                list.add(

                        new RequestResponse(

                                rs.getInt(1),
                                rs.getInt(2),
                                rs.getString(3),
                                rs.getString(4),
                                rs.getString(5),
                                rs.getString(6),
                                rs.getString(7)

                        )

                );

            }

            rs.close();
            ps.close();
            con.close();

        } catch (Exception e) {

            e.printStackTrace();

        }

        return list;

    }

    // ==========================
    // ACCEPT
    // ==========================
    public Map<String, Object> accept(int requestId) {

        return updateStatus(requestId, "Accepted");

    }

    // ==========================
    // REJECT
    // ==========================
    public Map<String, Object> reject(int requestId) {

        return updateStatus(requestId, "Rejected");

    }

    // ==========================
    // UPDATE STATUS
    // ==========================
    private Map<String, Object> updateStatus(int requestId,
                                             String status) {

        Map<String, Object> map = new HashMap<>();

        try {

            Connection con = DatabaseConfig.getConnection();

            String sql =
                    "UPDATE requests SET status=? WHERE id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, status);
            ps.setInt(2, requestId);

            int row = ps.executeUpdate();

            ps.close();
            con.close();

            map.put("success", row > 0);

        } catch (Exception e) {

            e.printStackTrace();

            map.put("success", false);

        }

        return map;
    }
    // ==========================
// RECEIVER HISTORY
// ==========================
    public List<RequestResponse> getReceiverRequests(int receiverId){

        List<RequestResponse> list = new ArrayList<>();

        try{

            Connection con = DatabaseConfig.getConnection();

            String sql =
        "SELECT " +
        "r.id, " +
        "u.id, " +
        "u.name, " +
        "b.blood_group, " +
        "u.phone, " +
        "b.district, " +
        "r.status " +
        "FROM requests r " +
        "INNER JOIN users u ON r.donor_id=u.id " +
        "INNER JOIN blood_info b ON u.id=b.user_id " +
        "WHERE r.receiver_id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, receiverId);

            ResultSet rs = ps.executeQuery();

            while(rs.next()){

                list.add(

                        new RequestResponse(

                                rs.getInt(1),      // requestId
                                rs.getInt(2),      // donorId
                                rs.getString(3),   // name
                                rs.getString(4),   // blood_group
                                rs.getString(5),   // phone
                                rs.getString(6),   // district
                                rs.getString(7)    // status

                        )

                );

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