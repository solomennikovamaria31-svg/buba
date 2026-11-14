package org.example;

public interface StatusChange {

    void changeStatus(MedicineStatus newStatus);
    MedicineStatus getStatus();
}
