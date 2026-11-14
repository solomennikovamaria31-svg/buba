package org.example;

import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

public class MedicineTest {

    private Medicine medicine;
    private Patient patient;
    private Substance substance;

    @Before
    public void setUp() {
        medicine = new Tablet("Нурофен", "Великобритания", "12.2028", true);
        patient = new Patient(70.0, 175, 30, 10.0, "Иванов");
        substance = new Substance("Ибупрофен", 400.0);
    }

    @Test
    public void getName() {
        assertEquals("Нурофен", medicine.getName());
    }

    @Test
    public void getCountry() {
        assertEquals("Великобритания", medicine.getCountry());
    }

    @Test
    public void getExpirationDate() {
        assertEquals("12.2028", medicine.getExpirationDate());
    }

    @Test
    public void getFormOfRelease() {
        assertEquals("Tablet", medicine.getFormOfRelease());
    }

    @Test
    public void changeStatus() {
        assertEquals(MedicineStatus.recipe, medicine.getStatus());
        medicine.changeStatus(MedicineStatus.allowed);
        assertEquals(MedicineStatus.allowed, medicine.getStatus());
        medicine.changeStatus(MedicineStatus.banned);
        assertEquals(MedicineStatus.banned, medicine.getStatus());
    }

    @Test
    public void getStatus() {
        assertNotNull(medicine.getStatus());
        assertEquals(MedicineStatus.recipe, medicine.getStatus());
    }

    @Test
    public void addSubstance() {
        assertNull(medicine.getSubstance());
        medicine.addSubstance(substance);
        assertNotNull(medicine.getSubstance());
        assertEquals("Ибупрофен", medicine.getSubstance().name());
        assertEquals(400.0, substance.dose(), 0.001);
    }

    @Test
    public void getSubstance() {
        medicine.addSubstance(substance);
        assertNotNull(medicine.getSubstance());
        assertEquals(substance, medicine.getSubstance());
    }

    @Test
    public void updateSubstance() {
        medicine.addSubstance(substance);
        assertEquals(400.0, medicine.getSubstance().dose(), 0.001);
        Substance newSubstance = new Substance("Парацетамол", 500.0);
        medicine.updateSubstance(newSubstance);
        assertEquals("Парацетамол", medicine.getSubstance().name());
        assertEquals(500.0, medicine.getSubstance().dose(), 0.001);
    }

    @Test
    public void calcDose() {
        medicine.addSubstance(substance);
        double dose = medicine.calcDose(patient);
        assertEquals(700.0, dose, 0.001);
    }

    @Test
    public void typeOfResearch() {
        medicine.typeOfResearch(Research.toxicology);
        assertTrue(true);
    }
}