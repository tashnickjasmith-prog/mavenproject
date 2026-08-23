/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */

import java.util.List;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import part2.hospitalsystem1.Inpatient;
import part2.hospitalsystem1.Patient;
import part2.hospitalsystem1.PatientCategory;
import part2.hospitalsystem1.Ward;

/**
 *
 * @author mecer
 */
public class HospitalSystem {

    private boolean registerPatient(Patient p) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    private short getTotalRegisteredPatients() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    private Patient searchPatient(String p002) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    private boolean updatePatient(String p003, String kagiso, String van_Wyk, int i, String male, String chronic_back_pain) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    private boolean deletePatient(String p004) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    private List<Patient> sortBySurname() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    private List<Patient> sortByPatientID() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    private String allocateBed(String p100) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    private short getTotalOccupiedBeds() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    private boolean releaseBed(String p101) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    private Object getWard() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    private double getWardOccupancyPercentage() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

   
   class HospitalSystemTest {

    private HospitalSystem system;

    @BeforeEach
    void setUp() {
        system = new HospitalSystem();
    }

    // ---------- Patient Management ----------

    @Test
    void testRegisterPatient() {
        Patient p = new Patient("P001", "Thandiwe", "Mokoena", 29, "Female", "Flu", PatientCategory.OUTPATIENT);
        assertTrue(system.registerPatient(p));
        assertEquals(1, system.getTotalRegisteredPatients());
    }

    @Test
    void testPreventDuplicatePatientIDs() {
        Patient p1 = new Patient("P001", "Thandiwe", "Mokoena", 29, "Female", "Flu", PatientCategory.OUTPATIENT);
        Patient p2 = new Patient("P001", "Sipho", "Dlamini", 40, "Male", "Sprain", PatientCategory.EMERGENCY);
        assertTrue(system.registerPatient(p1));
        assertFalse(system.registerPatient(p2)); // duplicate ID should be rejected
        assertEquals(1, system.getTotalRegisteredPatients());
    }

    @Test
    void testSearchPatient() {
        Patient p = new Patient("P002", "Lerato", "Nkosi", 22, "Female", "Migraine", PatientCategory.OUTPATIENT);
        system.registerPatient(p);

        Patient found = system.searchPatient("P002");
        assertNotNull(found);
        assertEquals("Nkosi", found.getLastName());

        assertNull(system.searchPatient("P999"));
    }

    @Test
    void testUpdatePatientDetails() {
        Patient p = new Patient("P003", "Kagiso", "Van Wyk", 31, "Male", "Back pain", PatientCategory.OUTPATIENT);
        system.registerPatient(p);

        boolean updated = system.updatePatient("P003", "Kagiso", "Van Wyk", 32, "Male", "Chronic back pain");
        assertTrue(updated);
        assertEquals(32, system.searchPatient("P003").getAge());
        assertEquals("Chronic back pain", system.searchPatient("P003").getMedicalCondition());
    }

    @Test
    void testDeletePatient() {
        Patient p = new Patient("P004", "Naledi", "Botha", 45, "Female", "Allergy", PatientCategory.EMERGENCY);
        system.registerPatient(p);

        assertTrue(system.deletePatient("P004"));
        assertNull(system.searchPatient("P004"));
        assertFalse(system.deletePatient("P004")); // already deleted
    }

    @Test
    void testSortPatientsBySurname() {
        system.registerPatient(new Patient("P010", "A", "Zulu", 20, "M", "x", PatientCategory.OUTPATIENT));
        system.registerPatient(new Patient("P011", "B", "Adams", 21, "F", "y", PatientCategory.OUTPATIENT));
        system.registerPatient(new Patient("P012", "C", "Mokoena", 22, "M", "z", PatientCategory.OUTPATIENT));

        List<Patient> sorted = system.sortBySurname();
        assertEquals("Adams", sorted.get(0).getLastName());
        assertEquals("Mokoena", sorted.get(1).getLastName());
        assertEquals("Zulu", sorted.get(2).getLastName());
    }

    @Test
    void testSortPatientsByID() {
        system.registerPatient(new Patient("P020", "A", "Zulu", 20, "M", "x", PatientCategory.OUTPATIENT));
        system.registerPatient(new Patient("P005", "B", "Adams", 21, "F", "y", PatientCategory.OUTPATIENT));

        List<Patient> sorted = system.sortByPatientID();
        assertEquals("P005", sorted.get(0).getPatientID());
        assertEquals("P020", sorted.get(1).getPatientID());
    }

    // ---------- Bed Management ----------

    @Test
    void testAllocateBed() {
        Inpatient p = new Inpatient("P100", "Sarah", "Naidoo", 50, "Female", "Surgery recovery", 1);
        system.registerPatient(p);

        String bed = system.allocateBed("P100");
        assertNotNull(bed);
        assertEquals("B01", bed); // first available bed
        assertEquals("B01", p.getBedNumber());
        assertEquals(1, system.getTotalOccupiedBeds());
    }

    @Test
    void testReleaseBed() {
        Inpatient p = new Inpatient("P101", "Themba", "Khumalo", 60, "Male", "Pneumonia", 1);
        system.registerPatient(p);
        system.allocateBed("P101");

        assertTrue(system.releaseBed("P101"));
        assertEquals("Not Allocated", p.getBedNumber());
        assertEquals(0, system.getTotalOccupiedBeds());
    }

    @Test
    void testPreventAllocatingOccupiedBed() {
        Inpatient p1 = new Inpatient("P102", "Ayanda", "Mahlangu", 33, "Male", "Fracture", 1);
        system.registerPatient(p1);
        String bedNumber = system.allocateBed("P102");

        // Directly attempting to allocate the same bed number again on the ward must fail
        assertFalse(((Ward)system.getWard()).allocateBed(bedNumber, "P999"));
        
    }

    @Test
    void testPreventBedAllocationWhenAllBedsAreOccupied() {
        // Fill all 20 beds
        for (int i = 1; i <= Ward.TOTAL_BEDS; i++) {
            Inpatient p = new Inpatient("P" + i, "First" + i, "Last" + i, 30, "Male", "Condition", 1);
            system.registerPatient(p);
            assertNotNull(system.allocateBed("P" + i));
        }
        assertEquals(Ward.TOTAL_BEDS, system.getTotalOccupiedBeds());

        // 21st inpatient should not be allocated a bed
        Inpatient overflow = new Inpatient("P999", "Extra", "Patient", 40, "Female", "Condition", 1);
        system.registerPatient(overflow);
        assertNull(system.allocateBed("P999"));
        assertEquals("Not Allocated", overflow.getBedNumber());
    }

    @Test
    void testOnlyInpatientsCanBeAllocatedABed() {
        Patient outpatient = new Patient("P200", "Zanele", "Cele", 27, "Female", "Checkup", PatientCategory.OUTPATIENT);
        system.registerPatient(outpatient);
        assertNull(system.allocateBed("P200"));
    }

    @Test
    void testWardOccupancyPercentage() {
        Inpatient p = new Inpatient("P300", "Bongani", "Ngcobo", 55, "Male", "Diabetes", 1);
        system.registerPatient(p);
        system.allocateBed("P300");

        double expected = (1.0 / Ward.TOTAL_BEDS) * 100.0;
        assertEquals(expected, system.getWardOccupancyPercentage(), 0.001);
    }
   
    
   }
}
   
