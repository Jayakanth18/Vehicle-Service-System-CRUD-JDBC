// src/com/example/vehicleservice/service/VehicleService.java
package com.example.vehicleservice.service;

import com.example.vehicleservice.dao.VehicleDAO;
import com.example.vehicleservice.model.Vehicle;

import java.sql.SQLException;
import java.util.List;

public class VehicleService {
    private VehicleDAO vehicleDAO;

    public VehicleService() {
        this.vehicleDAO = new VehicleDAO();
    }

    public void registerVehicle(Vehicle vehicle) {
        try {
            // Future business logic can go here (e.g., validation)
            vehicleDAO.addVehicle(vehicle);
        } catch (SQLException e) {
            e.printStackTrace(); // Proper error handling should be implemented
        }
    }

    public List<Vehicle> viewAllVehicles() {
        try {
            return vehicleDAO.getAllVehicles();
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

    public void updateVehicleDetails(Vehicle vehicle) {
        try {
            vehicleDAO.updateVehicle(vehicle);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void removeVehicle(int vehicleId) {
        try {
            vehicleDAO.deleteVehicle(vehicleId);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}