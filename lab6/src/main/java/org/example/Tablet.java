package org.example;

public class Tablet extends Medicine {
    private final boolean shell;

    public Tablet(String name, String country, String expirationDate, boolean shell) {
        super(name, country, expirationDate);
        this.shell = shell;
    }

    @Override
    public String getFormOfRelease() {
        return "Tablet";
    }

    public boolean isShell() {
        return shell;
    }

    public double calcDose(Patient patient) {
        return patient.weight() * 10.0;
    }
}
