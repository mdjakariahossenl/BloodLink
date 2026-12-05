package com.bloodlink.bloodlink_backend.service;

import com.bloodlink.bloodlink_backend.model.Donor;
import com.bloodlink.bloodlink_backend.config.DatabaseConfig;
import org.springframework.stereotype.Service;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

@Service
public class DatabaseService {

    public List<Donor> searchDonor(String blood, String district) {

        List<Donor> list = new ArrayList<>();

        String sql =
                "SELECT u.id,u.name,b.blood_group,b.phone,b.district,b.address " +
                "FROM users u " +
                "INNER JOIN blood_info b " +
                "ON u.id=b.user_id " +
                "WHERE b.blood_group=? " +
                "AND b.district=? " +
                "AND b.available=1";

        try {

            Connection con = DatabaseConfig.getConnection();

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, blood);
            ps.setString(2, district);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                list.add(

                        new Donor(

                                rs.getInt("id"),
                                rs.getString("name"),
                                rs.getString("blood_group"),
                                rs.getString("phone"),
                                rs.getString("district"),
                                rs.getString("address")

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

}