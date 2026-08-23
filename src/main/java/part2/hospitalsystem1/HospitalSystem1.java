/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package part2.hospitalsystem1;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/**
 *
 * @author mecer
 */
public class HospitalSystem1 {

  
       

    private final List<Patient> patients;
    private final Ward ward;

    /**
     *
     */
    
    public HospitalSystem1 () {
        
        this.patients = new ArrayList<>();
        this.ward = new Ward();
    }

    public Ward getWard() {
        return ward;
    }

    public List<Patient> getPatients() {
        return patients;
    }

    // ---------- Feature 1: Patient Management ----------

    /**
     * Registers a new patient. Returns false if the Patient ID already exists
     * (Patient IDs must be unique).
     */
    public boolean registerPatient(Patient patient) {
        if (searchPatient(patient.getPatientID()) != null) {
            return false; // duplicate Patient ID
        }
        patients.add(patient);
        return true;
    }

    /**
     * Searches for a patient by Patient ID. Returns null if not found.
     */
    public Patient searchPatient(String patientID) {
        for (Patient p : patients) {
            if (p.getPatientID().equalsIgnoreCase(patientID)) {
                return p;
            }
        }
        return null;
    }

    /**
     * Updates the mutable details of an existing patient (name, age, gender,
     * medical condition). Patient ID and category are not changed here.
     * Returns false if the patient does not exist.
     */
    public boolean updatePatient(String patientID, String firstName, String lastName,
                                  int age, String gender, String medicalCondition) {
        Patient p = searchPatient(patientID);
        if (p == null) {
            return false;
        }
        p.setFirstName(firstName);
        p.setLastName(lastName);
        p.setAge(age);
        p.setGender(gender);
        p.setMedicalCondition(medicalCondition);
        return true;
    }

    /**
     * Deletes a patient by Patient ID. If the patient is an Inpatient
     * currently occupying a bed, that bed is released first.
     * Returns false if the patient does not exist.
     */
    public boolean deletePatient(String patientID) {
        Patient p = searchPatient(patientID);
        if (p == null) {
            return false;
        }
        if (p instanceof Inpatient) {
            Inpatient inpatient = (Inpatient) p;
            if (!inpatient.getBedNumber().equals("Not Allocated")) {
                ward.releaseBed(inpatient.getBedNumber());
            }
        }
        patients.remove(p);
        return true;
    }

    public void displayAllPatients() {
        System.out.println("\n--- Registered Patients (" + patients.size() + ") ---");
        if (patients.isEmpty()) {
            System.out.println("No patients registered.");
            return;
        }
        for (Patient p : patients) {
            p.displayDetails();
        }
    }

    public List<Patient> sortBySurname() {
        List<Patient> sorted = new ArrayList<>(patients);
        sorted.sort(Comparator.comparing(Patient::getLastName, String.CASE_INSENSITIVE_ORDER));
        return sorted;
    }

    public List<Patient> sortByPatientID() {
        List<Patient> sorted = new ArrayList<>(patients);
        Collections.sort(sorted); // uses Patient.compareTo (by Patient ID)
        return sorted;
    }

    // ---------- Feature 2: Bed Management ----------

    /**
     * Allocates the next available bed to the given Inpatient.
     * Returns null if the patient is not a registered Inpatient,
     * or if no beds are available.
     */
    public String allocateBed(String patientID) {
        Patient p = searchPatient(patientID);
        if (!(p instanceof Inpatient)) {
            return null; // only inpatients may be allocated a bed
        }
        Inpatient inpatient = (Inpatient) p;
        if (!inpatient.getBedNumber().equals("Not Allocated")) {
            return null; // already has a bed
        }
        Bed bed = ward.getFirstAvailableBed();
        if (bed == null) {
            return null; // no beds available
        }
        ward.allocateBed(bed.getBedNumber(), patientID);
        inpatient.setBedNumber(bed.getBedNumber());
        return bed.getBedNumber();
    }

    /**
     * Releases the bed occupied by the given patient (i.e. discharges them).
     * Returns false if the patient is not found, is not an Inpatient,
     * or does not currently occupy a bed.
     */
    public boolean releaseBed(String patientID) {
        Patient p = searchPatient(patientID);
        if (!(p instanceof Inpatient)) {
            return false;
        }
        Inpatient inpatient = (Inpatient) p;
        if (inpatient.getBedNumber().equals("Not Allocated")) {
            return false;
        }
        boolean released = ward.releaseBed(inpatient.getBedNumber());
        if (released) {
            inpatient.setBedNumber("Not Allocated");
        }
        return released;
    }

    // ---------- Feature 3: Reports ----------

    public int getTotalRegisteredPatients() {
        return patients.size();
    }

    public int getTotalOccupiedBeds() {
        return ward.countOccupiedBeds();
    }

    public double getWardOccupancyPercentage() {
        return ward.occupancyPercentage();
    }

    public void printFullReport() {
        System.out.println("\n============= WARD REPORT =============");
        displayAllPatients();
        ward.displayAvailableBeds();
        ward.displayOccupiedBeds();
        System.out.println("\nTotal Registered Patients : " + getTotalRegisteredPatients());
        System.out.println("Total Occupied Beds       : " + getTotalOccupiedBeds());
        System.out.printf("Ward Occupancy            : %.1f%%%n", getWardOccupancyPercentage());
        System.out.println("=========================================\n");
    }
}

    


