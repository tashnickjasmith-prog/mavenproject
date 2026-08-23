/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package part2.hospitalsystem1;

/**
 *
 * @author mecer
 */

    public class Inpatient extends Patient {

    private int wardNumber;
    private String bedNumber; // e.g. "B01"; "Not Allocated" until a bed is assigned

    public Inpatient(String patientID, String firstName, String lastName, int age,
                      String gender, String medicalCondition, int wardNumber) {
        // Category is always INPATIENT for this subclass
        super(patientID, firstName, lastName, age, gender, medicalCondition, PatientCategory.INPATIENT);
        this.wardNumber = wardNumber;
        this.bedNumber = "Not Allocated";
    }

    public int getWardNumber() {
        return wardNumber;
    }

    public void setWardNumber(int wardNumber) {
        this.wardNumber = wardNumber;
    }

    public String getBedNumber() {
        return bedNumber;
    }

    public void setBedNumber(String bedNumber) {
        this.bedNumber = bedNumber;
    }

    /**
     * Overrides displayDetails() to include ward and bed information,
     * as required by the assignment specification.
     */
    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println("Ward Number       : " + wardNumber);
        System.out.println("Bed Number        : " + bedNumber);
    }
}


