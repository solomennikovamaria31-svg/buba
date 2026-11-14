package org.example;

public class Ointment extends Medicine {
    private final String baseType;
    private final String applicationArea;

    public Ointment(String name, String country, String expirationDate,
                    String baseType, String applicationArea) {
        super(name, country, expirationDate);
        this.baseType = baseType;
        this.applicationArea = applicationArea;
    }

    public String getFormOfRelease() {
        return "Ointment";
    }

    public String getBaseType() {
        return baseType;
    }

    public String getApplicationArea() {
        return applicationArea;
    }

    public double calculateAbsorptionRate(double areaCm2) {

        return switch (baseType) {
            case "Крем" -> areaCm2 * 0.2;
            case "Гель" -> areaCm2 * 0.5;
            case "Лимент" -> areaCm2 * 0.6;
            default -> areaCm2 * 0.1;
        };
    }

    public double calcDose(Patient patient) {
        return patient.areaProblemSkin() * 0.05;
    }
}