package com.traffic.dao;

import java.sql.*;
import com.traffic.db.DBConnection;

public class ViolationDAO {

    public boolean vehicleExists(int id) {
        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(
                "SELECT * FROM vehicles WHERE id=?"
            );
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            return rs.next();

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    public void addViolation(int vehicleId, String type, double fine) {
        try {
            if (!vehicleExists(vehicleId)) {
                System.out.println("❌ Vehicle ID not found!");
                return;
            }

            Connection con = DBConnection.getConnection();

            String query = "INSERT INTO violations(vehicle_id, violation_type, fine_amount) VALUES (?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, vehicleId);
            ps.setString(2, type);
            ps.setDouble(3, fine);

            ps.executeUpdate();

            System.out.println("Violation Recorded Successfully");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}