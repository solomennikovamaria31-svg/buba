package org.example;

public abstract class Medicine implements StatusChange, ManageSubstance, ResearchManage, CalculateDose {

    private final String name;
    private final String country;
    private final String expirationDate;

    private Substance substance;
    private MedicineStatus status = MedicineStatus.recipe;

    public Medicine(String name, String country, String expirationDate) {
        this.name = name;
        this.country = country;
        this.expirationDate = expirationDate;
    }

    public String getName() {
        return name;
    }

    public String getCountry() {
        return country;
    }

    public String getExpirationDate() {
        return expirationDate;
    }

    public abstract String getFormOfRelease();

    public void changeStatus(MedicineStatus newStatus) {
        this.status = newStatus;
    }

    public MedicineStatus getStatus() {
        return status;
    }

    public void addSubstance(Substance s) {
        this.substance = s;
    }

    public Substance getSubstance() {
        return substance;
    }

    public void updateSubstance(Substance newS) {
        this.substance = newS;
    }

    public abstract double calcDose(Patient patient);

    public void typeOfResearch(Research type) {
        System.out.println("  Проведено исследование [" + type + "] для препарата " + name);
    }

}