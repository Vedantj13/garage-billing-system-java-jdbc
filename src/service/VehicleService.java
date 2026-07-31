package service;

import config.DbConfig;
import entity.Vehicle;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class VehicleService {

    public void addVehicle(Vehicle vehicle) throws SQLException
    {
        Connection conn = DbConfig.getConnection();

        PreparedStatement ps =
                conn.prepareStatement("INSERT INTO vehicles(customer_id,number_plate,model) VALUES(?,?,?)");

        ps.setInt(1,vehicle.getCustomer_id());
        ps.setString(2,vehicle.getNumber_plate());
        ps.setString(3,vehicle.getModel());

        ps.executeUpdate();
        conn.close();
    }

    public Vehicle getVehicleById(int id) throws SQLException
    {
        Connection conn = DbConfig.getConnection();
        PreparedStatement ps = conn.prepareStatement("SELECT * FROM vehicles WHERE id=?");

        ps.setInt(1,id);
        ResultSet rs = ps.executeQuery();
        Vehicle vehicle = null;

        if (rs.next())
        {
            vehicle = new Vehicle(

                    rs.getInt("id"),
                    rs.getInt("customer_id"),
                    rs.getString("number_plate"),
                    rs.getString("model")
            );
        }
        conn.close();
        return vehicle;
    }
}
