# Vehicle Service Center Management System

This is a simple Java application that demonstrates a fully functional CRUD (Create, Read, Update, Delete) system for managing vehicles in a service center. It is built using JDBC for database connectivity and follows a clean, layered architectural pattern.

## Features

* **Add Vehicle:** Register a new vehicle into the system.
* **View All Vehicles:** List all vehicles currently in the database.
* **Update Vehicle:** Modify the details of an existing vehicle.
* **Delete Vehicle:** Remove a vehicle from the system.

## Architecture

The project is built using a 4-tier layered architecture to separate concerns and make the application more maintainable and scalable.



1.  **Presentation Layer (UI):** `main.Main.java`
    * A simple Command-Line Interface (CLI) for user interaction.
    * It takes user input and calls the Service layer.

2.  **Service Layer (Business Logic):** `service.VehicleService.java`
    * Acts as a bridge between the UI and the DAO.
    * This layer contains the core application logic (e.g., validation, business rules).

3.  **DAO (Data Access Object) Layer:** `dao.VehicleDAO.java`
    * The only layer that communicates directly with the database.
    * It handles all SQL queries and JDBC operations.

4.  **Model/Entity Layer:** `model.Vehicle.java`
    * A simple POJO (Plain Old Java Object) that represents the data (a vehicle).

## Technology Stack

* **Java (JDK 8+):** The core programming language.
* **JDBC (Java Database Connectivity):** For connecting to the database.
* **MySQL:** The relational database used to store vehicle data.
* **Maven:** For project building and dependency management.

---

## Setup and Installation

Follow these steps to get the project running on your local machine.

### 1. Prerequisites

* **Java JDK (8 or higher):** Ensure you have the Java Development Kit installed.
* **Apache Maven:** Ensure you have Maven installed and configured.
* **MySQL Server:** A running instance of MySQL database.

### 2. Database Setup

1.  Open your MySQL client (like MySQL Workbench or the command-line client).
2.  Create a new database.
    ```sql
    CREATE DATABASE vehicle_service_db;
    ```
3.  Use the new database.
    ```sql
    USE vehicle_service_db;
    ```
4.  Create the `vehicles` table by running the following script:
    ```sql
    CREATE TABLE vehicles (
        vehicle_id INT AUTO_INCREMENT PRIMARY KEY,
        make VARCHAR(50) NOT NULL,
        model VARCHAR(50) NOT NULL,
        year INT NOT NULL,
        license_plate VARCHAR(20) UNIQUE NOT NULL
    );
    ```

### 3. Project Configuration

1.  **Clone the Repository (or setup the project):**
    ```bash
    # If you have pushed it to Git
    git clone [https://github.com/YourUsername/VehicleServiceSystem.git](https://github.com/YourUsername/VehicleServiceSystem.git)
    cd VehicleServiceSystem
    ```
2.  **Configure Database Connection:**
    * Open the file: `src/main/java/com/example/vehicleservice/util/DBUtil.java`
    * Find these lines and change the `USER` and `PASSWORD` to match your MySQL credentials.
    ```java
    private static final String URL = "jdbc:mysql://localhost:3306/vehicle_service_db";
    private static final String USER = "your_username"; // <-- Change this
    private static final String PASSWORD = "your_password"; // <-- Change this
    ```

### 4. Build and Run

1.  **Build with Maven:**
    * Open a terminal in the project's root directory (where `pom.xml` is).
    * Run the Maven build command:
    ```bash
    mvn clean install
    ```
2.  **Run the Application (from Eclipse/IDE):**
    * Find the `Main.java` file in the `com.example.vehicleservice.main` package.
    * Right-click on the file and select **Run As > Java Application**.

3.  **Run the Application (from Command Line):**
    * After building with Maven, you can run the compiled application. (Note: This requires configuring the `pom.xml` to include the main class, but running from the IDE is simpler for this project).
