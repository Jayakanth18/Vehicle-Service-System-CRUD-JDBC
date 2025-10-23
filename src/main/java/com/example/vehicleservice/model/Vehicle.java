package com.example.vehicleservice.model;

public class Vehicle {
    private int vehicleId;
    private String make;
    private String model;
    private int year;
    private String licensePlate;

    // Constructors
    public Vehicle() {}

    public Vehicle(String make, String model, int year, String licensePlate) {
        this.make = make;
        this.model = model;
        this.year = year;
        this.licensePlate = licensePlate;
    }

    // Getters and Setters (essential for accessing private fields)
    public int getVehicleId() { return vehicleId; }
    public void setVehicleId(int vehicleId) { this.vehicleId = vehicleId; }
    public String getMake() { return make; }
    public void setMake(String make) { this.make = make; }
    public String getModel() { return model; }
    public void setModel(String model) { this.model = model; }
    public int getYear() { return year; }
    public void setYear(int year) { this.year = year; }
    public String getLicensePlate() { return licensePlate; }
    public void setLicensePlate(String licensePlate) { this.licensePlate = licensePlate; }

    @Override
    public String toString() {
        return "Vehicle [ID=" + vehicleId + ", Make=" + make + ", Model=" + model +
               ", Year=" + year + ", License Plate=" + licensePlate + "]";
    }
}