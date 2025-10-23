// src/com/example/vehicleservice/main/Main.java
package com.example.vehicleservice.main;

import com.example.vehicleservice.model.Vehicle;
import com.example.vehicleservice.service.VehicleService;

import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        VehicleService vehicleService = new VehicleService();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- Vehicle Service Center Management System ---");
            System.out.println("1. Add New Vehicle");
            System.out.println("2. View All Vehicles");
            System.out.println("3. Update Vehicle");
            System.out.println("4. Delete Vehicle");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");

            int choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            switch (choice) {
                case 1:
                    System.out.print("Enter Make: ");
                    String make = scanner.nextLine();
                    System.out.print("Enter Model: ");
                    String model = scanner.nextLine();
                    System.out.print("Enter Year: ");
                    int year = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("Enter License Plate: ");
                    String plate = scanner.nextLine();
                    vehicleService.registerVehicle(new Vehicle(make, model, year, plate));
                    System.out.println("Vehicle added successfully!");
                    break;
                case 2:
                    List<Vehicle> vehicles = vehicleService.viewAllVehicles();
                    System.out.println("\n--- All Vehicles ---");
                    for (Vehicle v : vehicles) {
                        System.out.println(v);
                    }
                    break;
                case 3:
                     System.out.print("Enter Vehicle ID to update: ");
                     int updateId = scanner.nextInt();
                     scanner.nextLine();
                     // In a real app, you would first retrieve the vehicle to show current details
                     System.out.print("Enter new Make: ");
                     String newMake = scanner.nextLine();
                     System.out.print("Enter new Model: ");
                     String newModel = scanner.nextLine();
                     System.out.print("Enter new Year: ");
                     int newYear = scanner.nextInt();
                     scanner.nextLine();
                     System.out.print("Enter new License Plate: ");
                     String newPlate = scanner.nextLine();
                     Vehicle updatedVehicle = new Vehicle(newMake, newModel, newYear, newPlate);
                     updatedVehicle.setVehicleId(updateId);
                     vehicleService.updateVehicleDetails(updatedVehicle);
                     System.out.println("Vehicle updated successfully!");
                     break;
                case 4:
                    System.out.print("Enter Vehicle ID to delete: ");
                    int deleteId = scanner.nextInt();
                    vehicleService.removeVehicle(deleteId);
                    System.out.println("Vehicle deleted successfully!");
                    break;
                case 5:
                    System.out.println("Exiting application. Goodbye!");
                    scanner.close();
                    return;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }
}