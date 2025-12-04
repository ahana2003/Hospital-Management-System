package HospitalManagementSystem;

import java.sql.*;
import java.util.Scanner;

public class Doctor {

    private Connection connection;
    private Scanner scanner;

    public Doctor(Connection connection, Scanner scanner) {
        this.connection = connection;
        this.scanner = scanner;
    }

    public void addDoctor() {
        scanner.nextLine();
        System.out.print("Enter Doctor Name: ");
        String name = scanner.nextLine();
        System.out.print("Enter Specialization: ");
        String specialization = scanner.nextLine();

        try {
            String query = "INSERT INTO doctors(name, specialization) VALUES (?,?)";
            PreparedStatement ps = connection.prepareStatement(query);
            ps.setString(1, name);
            ps.setString(2, specialization);

            if (ps.executeUpdate() > 0)
                System.out.println("Doctor Added Successfully!");
            else
                System.out.println("Failed to Add Doctor!");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void viewDoctors() {
        try {
            String query = "SELECT * FROM doctors";
            PreparedStatement ps = connection.prepareStatement(query);
            ResultSet rs = ps.executeQuery();

            System.out.println("+------------+----------------+--------------------------+");
            System.out.println("| Doctor Id  | Name           | Specialization           |");
            System.out.println("+------------+----------------+--------------------------+");

            while (rs.next()) {
                System.out.printf("| %-10d | %-14s | %-24s |\n",
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("specialization"));
            }

            System.out.println("+------------+----------------+--------------------------+");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public boolean getDoctorById(int id) {
        try {
            String query = "SELECT * FROM doctors WHERE id = ?";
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
