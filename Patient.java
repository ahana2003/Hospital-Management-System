package HospitalManagementSystem;

import java.sql.*;
import java.util.Scanner;

public class Patient {

    private Connection connection;
    private Scanner scanner;

    public Patient(Connection connection, Scanner scanner) {
        this.connection = connection;
        this.scanner = scanner;
    }

    public void addPatient() {
        scanner.nextLine();
        System.out.print("Enter Patient Name: ");
        String name = scanner.nextLine();
        System.out.print("Enter Patient Age: ");
        int age = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Enter Patient Gender: ");
        String gender = scanner.nextLine();

        try {
            String query = "INSERT INTO patients(name, age, gender) VALUES (?,?,?)";
            PreparedStatement ps = connection.prepareStatement(query);
            ps.setString(1, name);
            ps.setInt(2, age);
            ps.setString(3, gender);

            if (ps.executeUpdate() > 0)
                System.out.println("Patient Added Successfully!");
            else
                System.out.println("Failed to Add Patient!");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void viewPatients() {
        try {
            String query = "SELECT * FROM patients";
            PreparedStatement ps = connection.prepareStatement(query);
            ResultSet rs = ps.executeQuery();

            System.out.println("+------------+----------------+---------+----------------+");
            System.out.println("| Patient Id | Name           | Age     | Gender         |");
            System.out.println("+------------+----------------+---------+----------------+");

            while (rs.next()) {
                System.out.printf("| %-10d | %-14s | %-7d | %-14s |\n",
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getInt("age"),
                        rs.getString("gender"));
            }

            System.out.println("+------------+----------------+---------+----------------+");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public boolean getPatientById(int id) {
        try {
            String query = "SELECT * FROM patients WHERE id = ?";
            PreparedStatement ps = connection.prepareStatement(query);
            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();
            return rs.next();

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
}
