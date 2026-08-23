/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package part2.hospitalsystem1;

/**
 *
 * @author mecer
 */
public class Bed {
    
    private final String bedNumber; // e.g. "B01"
    private boolean occupied;
    private String patientID; // ID of the inpatient occupying the bed, or null

    public Bed(String bedNumber) {
        this.bedNumber = bedNumber;
        this.occupied = false;
        this.patientID = null;
    }

    public String getBedNumber() {
        return bedNumber;
    }

    public boolean isOccupied() {
        return occupied;
    }

    public String getPatientID() {
        return patientID;
    }

    /**
     * Allocates this bed to the given patient.
     */
    public void allocate(String patientID) {
        this.occupied = true;
        this.patientID = patientID;
    }

    /**
     * Releases this bed, clearing the assigned patient.
     */
    public void release() {
        this.occupied = false;
        this.patientID = null;
    }

    @Override
    public String toString() {
        return occupied ? bedNumber + " [Occupied - Patient " + patientID + "]"
                         : bedNumber + " [Available]";
    }
}


