package com.bloodlink.bloodlink_backend.service;

import com.bloodlink.bloodlink_backend.config.DatabaseConfig;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class SearchService {

    public List<Map<String, Object>> searchDonor(String bloodGroup,
                                                 String district) {

        List<Map<String, Object>> list = new ArrayList<>();

        try {

            Connection con = DatabaseConfig.getConnection();

            String sql =
                    "SELECT u.id,u.name,b.phone,b.blood_group,b.district,b.address " +
                    "FROM users u " +
                    "INNER JOIN blood_info b ON u.id=b.user_id " +
                    "WHERE u.role='Donor' " +
                    "AND b.available=1 " +
                    "AND b.blood_group=? " +
                    "AND b.district=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, bloodGroup);
            ps.setString(2, district);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Map<String, Object> donor = new HashMap<>();

                donor.put("userId", rs.getInt("id"));
                donor.put("name", rs.getString("name"));
                donor.put("phone", rs.getString("phone"));
                donor.put("bloodGroup", rs.getString("blood_group"));
                donor.put("district", rs.getString("district"));
                donor.put("address", rs.getString("address"));

                list.add(donor);

            }

            rs.close();
            ps.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;

    }

}