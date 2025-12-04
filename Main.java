package HospitalManagementSystem;

import java.sql.Connection;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Connection connection = DatabaseConnection.getConnection();
        Scanner scanner = new Scanner(System.in);

        Patient patient = new Patient(connection, scanner);
        Doctor doctor = new Doctor(connection, scanner);
        Appointment appointment = new Appointment(connection, scanner, patient, doctor);

        while (true) {
            System.out.println("\n===== HOSPITAL MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Patient");
            System.out.println("2. View Patients");
            System.out.println("3. Add Doctor");
            System.out.println("4. View Doctors");
            System.out.println("5. Schedule Appointment");
            System.out.println("6. View Appointments");
            System.out.println("7. Exit");
            System.out.print("Choose Option: ");

            int choice = scanner.nextInt();

            switch (choice) {
                case 1 -> patient.addPatient();
                case 2 -> patient.viewPatients();
                case 3 -> doctor.addDoctor();
                case 4 -> doctor.viewDoctors();
                case 5 -> appointment.scheduleAppointment();
                case 6 -> appointment.viewAppointments();
                case 7 -> {
                    System.out.println("Exiting...");
                    System.exit(0);
                }
                default -> System.out.println("Invalid Choice!");
            }
        }
    }
}
