/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package part2.hospitalsystem1;

/**
 *
 * @author mecer
 */

    public class Patient implements Comparable<Patient> {

    private String patientID;
    private String firstName;
    private String lastName;
    private int age;
    private String gender;
    private String medicalCondition;
    private PatientCategory category;

    public Patient(String patientID, String firstName, String lastName, int age,
                   String gender, String medicalCondition, PatientCategory category) {
        this.patientID = patientID;
        this.firstName = firstName;
        this.lastName = lastName;
        this.age = age;
        this.gender = gender;
        this.medicalCondition = medicalCondition;
        this.category = category;
    }

    // ---------- Getters and Setters ----------

    public String getPatientID() {
        return patientID;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getMedicalCondition() {
        return medicalCondition;
    }

    public void setMedicalCondition(String medicalCondition) {
        this.medicalCondition = medicalCondition;
    }

    public PatientCategory getCategory() {
        return category;
    }

    public void setCategory(PatientCategory category) {
        this.category = category;
    }

    /**
     * Displays the patient's details to the console.
     * Overridden by Inpatient to include ward and bed information.
     */
    public void displayDetails() {
        System.out.println("----------------------------------------");
        System.out.println("Patient ID       : " + patientID);
        System.out.println("Name              : " + firstName + " " + lastName);
        System.out.println("Age               : " + age);
        System.out.println("Gender            : " + gender);
        System.out.println("Medical Condition : " + medicalCondition);
        System.out.println("Category          : " + category);
    }

    /**
     * Natural ordering by Patient ID, used for sorting.
     */
    @Override
    public int compareTo(Patient other) {
        return this.patientID.compareToIgnoreCase(other.patientID);
    }

    @Override
    public String toString() {
        return patientID + " - " + firstName + " " + lastName + " (" + category + ")";
    }
}


