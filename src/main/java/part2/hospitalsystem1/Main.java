/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package part2.hospitalsystem1;

import java.util.List;
import java.util.Scanner;

/**
 *
 * @author mecer
 */
public class Main {
    

    private static final Scanner scanner = new Scanner(System.in);
    private static final HospitalSystem1 system = new HospitalSystem1();

    public static void main(String[] args) {
        
        
        boolean running = true;
        while (running) {
            System.out.println("\n===== MEDICARE HOSPITAL - MAIN MENU =====");
            System.out.println("1. Patient Management");
            System.out.println("2. Bed Management");
            System.out.println("3. Reports");
            System.out.println("4. Exit");
            int choice = readInt("Enter your choice: ", 1, 4);

            switch (choice) {
                case 1 -> patientManagementMenu();
                case 2 -> bedManagementMenu();
                case 3 -> reportsMenu();
                case 4 -> running = false;
            }
        }
        System.out.println("Thank you for using the MediCare Hospital system. Goodbye!");
        scanner.close();
    }

    // ---------- Patient Management ----------

    private static void patientManagementMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n----- Patient Management -----");
            System.out.println("1. Register a new patient");
            System.out.println("2. Search for a patient");
            System.out.println("3. Update a patient's details");
            System.out.println("4. Delete a patient");
            System.out.println("5. Display all patients");
            System.out.println("6. Display all patients sorted by surname");
            System.out.println("7. Display all patients sorted by Patient ID");
            System.out.println("8. Back to Main Menu");
            int choice = readInt("Enter your choice: ", 1, 8);

            switch (choice) {
                case 1 -> registerPatient();
                case 2 -> searchPatient();
                case 3 -> updatePatient();
                case 4 -> deletePatient();
                case 5 -> system.displayAllPatients();
                case 6 -> displayList(system.sortBySurname());
                case 7 -> displayList(system.sortByPatientID());
                case 8 -> back = true;
            }
        }
    }

    private static void registerPatient() {
        System.out.println("\n--- Register New Patient ---");
        String id = readNonEmpty("Patient ID: ");
        if (system.searchPatient(id) != null) {
            System.out.println("A patient with that ID is already registered. Registration cancelled.");
            return;
        }
        String firstName = readNonEmpty("First Name: ");
        String lastName = readNonEmpty("Last Name: ");
        int age = readInt("Age: ", 0, 150);
        String gender = readNonEmpty("Gender: ");
        String condition = readNonEmpty("Medical Condition: ");

        System.out.println("Patient Category:");
        System.out.println("1. Inpatient");
        System.out.println("2. Outpatient");
        System.out.println("3. Emergency");
        int catChoice = readInt("Select category: ", 1, 3);

        Patient patient;
        if (catChoice == 1) {
            patient = new Inpatient(id, firstName, lastName, age, gender, condition, 1);
        } else {
            PatientCategory category = (catChoice == 2) ? PatientCategory.OUTPATIENT : PatientCategory.EMERGENCY;
            patient = new Patient(id, firstName, lastName, age, gender, condition, category);
        }

        boolean success = system.registerPatient(patient);
        if (success) {
            System.out.println("Patient registered successfully.");
            if (catChoice == 1) {
                System.out.println("Note: use 'Bed Management' to allocate this inpatient a bed.");
            }
        } else {
            System.out.println("Registration failed - duplicate Patient ID.");
        }
    }

    private static void searchPatient() {
        String id = readNonEmpty("\nEnter Patient ID to search: ");
        Patient p = system.searchPatient(id);
        if (p == null) {
            System.out.println("No patient found with ID " + id);
        } else {
            p.displayDetails();
        }
    }

    private static void updatePatient() {
        String id = readNonEmpty("\nEnter Patient ID to update: ");
        Patient existing = system.searchPatient(id);
        if (existing == null) {
            System.out.println("No patient found with ID " + id);
            return;
        }
        System.out.println("Leave a field blank to keep its current value.");

        String firstName = readOptional("First Name [" + existing.getFirstName() + "]: ", existing.getFirstName());
        String lastName = readOptional("Last Name [" + existing.getLastName() + "]: ", existing.getLastName());
        String ageInput = readOptional("Age [" + existing.getAge() + "]: ", null);
        int age = existing.getAge();
        if (ageInput != null) {
            try {
                age = Integer.parseInt(ageInput);
            } catch (NumberFormatException e) {
                System.out.println("Invalid age entered - keeping previous value.");
            }
        }
        String gender = readOptional("Gender [" + existing.getGender() + "]: ", existing.getGender());
        String condition = readOptional("Medical Condition [" + existing.getMedicalCondition() + "]: ", existing.getMedicalCondition());

        system.updatePatient(id, firstName, lastName, age, gender, condition);
        System.out.println("Patient details updated successfully.");
    }

    private static void deletePatient() {
        String id = readNonEmpty("\nEnter Patient ID to delete: ");
        boolean success = system.deletePatient(id);
        System.out.println(success ? "Patient deleted successfully." : "No patient found with ID " + id);
    }

    private static void displayList(List<Patient> list) {
        System.out.println("\n--- Patients (" + list.size() + ") ---");
        if (list.isEmpty()) {
            System.out.println("No patients registered.");
        }
        for (Patient p : list) {
            p.displayDetails();
        }
    }

    // ---------- Bed Management ----------

    private static void bedManagementMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n----- Bed Management -----");
            System.out.println("1. Allocate a bed to an inpatient");
            System.out.println("2. Release a bed (discharge patient)");
            System.out.println("3. Display complete ward layout");
            System.out.println("4. Display available beds");
            System.out.println("5. Display occupied beds");
            System.out.println("6. Back to Main Menu");
            int choice = readInt("Enter your choice: ", 1, 6);

            switch (choice) {
                case 1 -> allocateBed();
                case 2 -> releaseBed();
                case 3 -> system.getWard().displayWardLayout();
                case 4 -> system.getWard().displayAvailableBeds();
                case 5 -> system.getWard().displayOccupiedBeds();
                case 6 -> back = true;
            }
        }
    }

    private static void allocateBed() {
        String id = readNonEmpty("\nEnter Patient ID to allocate a bed: ");
        Patient p = system.searchPatient(id);
        if (p == null) {
            System.out.println("No patient found with ID " + id);
            return;
        }
        if (!(p instanceof Inpatient)) {
            System.out.println("Only Inpatients may be allocated a hospital bed.");
            return;
        }
        String bedNumber = system.allocateBed(id);
        if (bedNumber != null) {
            System.out.println("Bed " + bedNumber + " allocated to patient " + id + ".");
        } else {
            Inpatient inpatient = (Inpatient) p;
            if (!inpatient.getBedNumber().equals("Not Allocated")) {
                System.out.println("This patient already occupies bed " + inpatient.getBedNumber() + ".");
            } else {
                System.out.println("Allocation failed - no beds are currently available.");
            }
        }
    }

    private static void releaseBed() {
        String id = readNonEmpty("\nEnter Patient ID to release/discharge: ");
        boolean success = system.releaseBed(id);
        System.out.println(success ? "Bed released successfully." : "Could not release a bed for that patient.");
    }

    // ---------- Reports ----------

    private static void reportsMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n----- Reports -----");
            System.out.println("1. Display all registered patients");
            System.out.println("2. Display all available beds");
            System.out.println("3. Display all occupied beds");
            System.out.println("4. Total number of registered patients");
            System.out.println("5. Total number of occupied beds");
            System.out.println("6. Ward occupancy percentage");
            System.out.println("7. Full ward report");
            System.out.println("8. Back to Main Menu");
            int choice = readInt("Enter your choice: ", 1, 8);

            switch (choice) {
                case 1 -> system.displayAllPatients();
                case 2 -> system.getWard().displayAvailableBeds();
                case 3 -> system.getWard().displayOccupiedBeds();
                case 4 -> System.out.println("Total registered patients: " + system.getTotalRegisteredPatients());
                case 5 -> System.out.println("Total occupied beds: " + system.getTotalOccupiedBeds());
                case 6 -> System.out.printf("Ward occupancy: %.1f%%%n", system.getWardOccupancyPercentage());
                case 7 -> system.printFullReport();
                case 8 -> back = true;
            }
        }
    }

    // ---------- Input helpers ----------

    private static int readInt(String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                int value = Integer.parseInt(input);
                if (value < min || value > max) {
                    System.out.println("Please enter a number between " + min + " and " + max + ".");
                    continue;
                }
                return value;
            } catch (NumberFormatException e) {
                System.out.println("Invalid input - please enter a whole number.");
            }
        }
    }

    private static String readNonEmpty(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            if (!input.isEmpty()) {
                return input;
            }
            System.out.println("This field cannot be empty.");
        }
    }

    /**
     * Reads an input line; returns defaultValue if the user leaves it blank.
     */
    private static String readOptional(String prompt, String defaultValue) {
        System.out.print(prompt);
        String input = scanner.nextLine().trim();
        return input.isEmpty() ? defaultValue : input;
    }
}


