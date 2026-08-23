/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package part2.hospitalsystem1;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author mecer
 */
public class Ward {
    

    public static final int ROWS = 4;
    public static final int COLUMNS = 5;
    public static final int TOTAL_BEDS = ROWS * COLUMNS;

    private final Bed[] beds;

    public Ward() {
        beds = new Bed[TOTAL_BEDS];
        for (int i = 0; i < TOTAL_BEDS; i++) {
            String bedNumber = String.format("B%02d", i + 1); // B01 ... B20
            beds[i] = new Bed(bedNumber);
        }
    }

    /**
     * Returns the Bed object matching the given bed number, or null if not found.
     */
    public Bed findBed(String bedNumber) {
        for (Bed bed : beds) {
            if (bed.getBedNumber().equalsIgnoreCase(bedNumber)) {
                return bed;
            }
        }
        return null;
    }

    /**
     * Returns the first available (unoccupied) bed, or null if the ward is full.
     */
    public Bed getFirstAvailableBed() {
        for (Bed bed : beds) {
            if (!bed.isOccupied()) {
                return bed;
            }
        }
        return null;
    }

    /**
     * Allocates the given bed number to a patient.
     * Returns false if the bed does not exist or is already occupied.
     * @param bedNumber
     * @param patientID
     * @return 
     */
    public boolean allocateBed(String bedNumber, String patientID) {
        Bed bed = findBed(bedNumber);
        if (bed == null || bed.isOccupied()) {
            return false;
        }
        bed.allocate(patientID);
        return true;
    }

    /**
     * Releases the given bed number.
     * Returns false if the bed does not exist or is already unoccupied.
     */
    public boolean releaseBed(String bedNumber) {
        Bed bed = findBed(bedNumber);
        if (bed == null || !bed.isOccupied()) {
            return false;
        }
        bed.release();
        return true;
    }

    public List<Bed> getAvailableBeds() {
        List<Bed> available = new ArrayList<>();
        for (Bed bed : beds) {
            if (!bed.isOccupied()) {
                available.add(bed);
            }
        }
        return available;
    }

    public List<Bed> getOccupiedBeds() {
        List<Bed> occupied = new ArrayList<>();
        for (Bed bed : beds) {
            if (bed.isOccupied()) {
                occupied.add(bed);
            }
        }
        return occupied;
    }

    public int countOccupiedBeds() {
        return getOccupiedBeds().size();
    }

    public double occupancyPercentage() {
        return (countOccupiedBeds() / (double) TOTAL_BEDS) * 100.0;
    }

    /**
     * Prints the complete ward layout as a 4 x 5 grid,
     * showing each bed number and its status.
     */
    public void displayWardLayout() {
        System.out.println("\n=========== WARD LAYOUT (4 x 5) ===========");
        for (int row = 0; row < ROWS; row++) {
            StringBuilder line = new StringBuilder();
            for (int col = 0; col < COLUMNS; col++) {
                Bed bed = beds[row * COLUMNS + col];
                String status = bed.isOccupied() ? "[X]" : "[ ]";
                line.append(String.format("%-4s%-4s ", bed.getBedNumber(), status));
            }
            System.out.println(line.toString());
        }
        System.out.println("[ ] = Available   [X] = Occupied");
        System.out.println("=============================================\n");
    }

    public void displayAvailableBeds() {
        System.out.println("\n--- Available Beds ---");
        List<Bed> available = getAvailableBeds();
        if (available.isEmpty()) {
            System.out.println("No beds are currently available.");
        } else {
            for (Bed bed : available) {
                System.out.println(bed);
            }
        }
    }

    public void displayOccupiedBeds() {
        System.out.println("\n--- Occupied Beds ---");
        List<Bed> occupied = getOccupiedBeds();
        if (occupied.isEmpty()) {
            System.out.println("No beds are currently occupied.");
        } else {
            for (Bed bed : occupied) {
                System.out.println(bed);
            }
        }
    }
}

    

