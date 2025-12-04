package HospitalManagementSystem;

import java.sql.*;
import java.util.Scanner;

public class Appointment {

    private Connection connection;
    private Scanner scanner;
    private Patient patient;
    private Doctor doctor;

    public Appointment(Connection connection, Scanner scanner, Patient patient, Doctor doctor) {
        this.connection = connection;
        this.scanner = scanner;
        this.patient = patient;
        this.doctor = doctor;
    }

    public void scheduleAppointment() {
        System.out.print("Enter Patient ID: ");
        int patientId = scanner.nextInt();

        if (!patient.getPatientById(patientId)) {
            System.out.println("❌ Invalid Patient ID!");
            return;
        }

        System.out.print("Enter Doctor ID: ");
        int doctorId = scanner.nextInt();

        if (!doctor.getDoctorById(doctorId)) {
            System.out.println("❌ Invalid Doctor ID!");
            return;
        }

        scanner.nextLine();
        System.out.print("Enter Appointment Date (YYYY-MM-DD): ");
        String date = scanner.nextLine();

        try {
            String query = "INSERT INTO appointments(patient_id, doctor_id, appointment_date) VALUES (?,?,?)";
            PreparedStatement ps = connection.prepareStatement(query);
            ps.setInt(1, patientId);
            ps.setInt(2, doctorId);
            ps.setString(3, date);

            if (ps.executeUpdate() > 0)
                System.out.println("✅ Appointment Scheduled Successfully!");
            else
                System.out.println("❌ Failed to Schedule Appointment!");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void viewAppointments() {
        try {
            String query =
                    "SELECT a.id, p.name AS patient, d.name AS doctor, a.appointment_date " +
                            "FROM appointments a " +
                            "JOIN patients p ON a.patient_id = p.id " +
                            "JOIN doctors d ON a.doctor_id = d.id";

            PreparedStatement ps = connection.prepareStatement(query);
            ResultSet rs = ps.executeQuery();

            System.out.println("+------------+----------------+----------------+------------------+");
            System.out.println("| App. ID    | Patient Name   | Doctor Name    | Appointment Date |");
            System.out.println("+------------+----------------+----------------+------------------+");

            while (rs.next()) {
                System.out.printf("| %-10d | %-14s | %-14s | %-16s |\n",
                        rs.getInt("id"),
                        rs.getString("patient"),
                        rs.getString("doctor"),
                        rs.getString("appointment_date"));
            }

            System.out.println("+------------+----------------+----------------+------------------+");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
