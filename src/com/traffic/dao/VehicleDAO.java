package com.traffic.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import com.traffic.db.DBConnection;
import com.traffic.model.Vehicle;

public class VehicleDAO {

    public void addVehicle(Vehicle v) {
        try {
            Connection con = DBConnection.getConnection();

            String query = "INSERT INTO vehicles(owner_name, vehicle_number) VALUES (?, ?)";

            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, v.getOwnerName());
            ps.setString(2, v.getVehicleNumber());

            ps.executeUpdate();

            System.out.println("Vehicle Added Successfully");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
