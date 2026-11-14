package org.example;

public class Solution extends Medicine {
    private final double concentration;
    private final String solventType;
    private final String administrationRoute;

    public Solution(String name, String country, String expirationDate,
                    double concentration, String solventType, String administrationRoute) {
        super(name, country, expirationDate);
        this.concentration = concentration;
        this.solventType = solventType;
        this.administrationRoute = administrationRoute;
    }

    @Override
    public String getFormOfRelease() {
        return "Solution";
    }

    public double getConcentration() {
        return concentration;
    }

    public String getSolventType() {
        return solventType;
    }

    public String getAdministrationRoute() {
        return administrationRoute;
    }

    public double calculateVolumeMl(double requiredDoseMg) {
        return requiredDoseMg / concentration;
    }

    public boolean isSuitableForRoute(String route) {
        return this.administrationRoute.equalsIgnoreCase(route);
    }

    public double calcDose(Patient patient) {
        double needMg = patient.weight() * 5.0;
        return needMg / concentration;
    }
}