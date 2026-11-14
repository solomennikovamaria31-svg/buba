package org.example;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sr = new Scanner(System.in);
        List<Medicine> medicines = new ArrayList<>();

        System.out.println("Введите ФИО пациента: ");
        String fullName = sr.nextLine();
        System.out.println("Введите вес пациента (кг): ");
        double weight = Double.parseDouble(sr.nextLine());
        System.out.println("Введите рост пациента (см): ");
        int height = Integer.parseInt(sr.nextLine());
        System.out.println("Введите возраст пациента: ");
        int age = Integer.parseInt(sr.nextLine());
        System.out.println("Введите площадь поражения кожи, если оно есть: ");
        double area = Double.parseDouble(sr.nextLine());

        Patient patient = new Patient(weight, height, age, area, fullName);

        System.out.println("\nВведите название действующего вещества: ");
        String substanceName = sr.nextLine();
        System.out.println("Введите дозу вещества (мг): ");
        double substanceDose = Double.parseDouble(sr.nextLine());

        Substance substance = new Substance(substanceName, substanceDose);

        System.out.println("\nСколько препаратов добавить: ");
        int medicineCount = Integer.parseInt(sr.nextLine());

        for (int i = 1; i <= medicineCount; i++) {
            System.out.println("\nПрепарат " + i + ":");
            System.out.println("Введите название препарата: ");
            String name = sr.nextLine();
            System.out.println("Введите страну-производителя: ");
            String country = sr.nextLine();
            System.out.println("Введите срок годности: ");
            String expiration = sr.nextLine();

            System.out.println("Выберите форму (1-таблетка, 2-мазь, 3-раствор): ");
            String form = sr.nextLine();

            if (form.equals("1")) {
                System.out.println("Есть оболочка? (да/нет): ");
                boolean shell = sr.nextLine().equalsIgnoreCase("да");
                medicines.add(new Tablet(name, country, expiration, shell));
            } else if (form.equals("2")) {
                System.out.println("Введите тип основы: ");
                String baseType = sr.nextLine();
                System.out.println("Введите зону нанесения: ");
                String appArea = sr.nextLine();
                medicines.add(new Ointment(name, country, expiration, baseType, appArea));
            } else {
                System.out.println("Введите концентрацию (мг/мл): ");
                double concentration = Double.parseDouble(sr.nextLine());
                System.out.println("Введите тип растворителя: ");
                String solvent = sr.nextLine();
                System.out.println("Введите путь введения: ");
                String route = sr.nextLine();
                medicines.add(new Solution(name, country, expiration, concentration, solvent, route));
            }
        }

        medicines.sort(new Comparator<Medicine>() {
            public int compare(Medicine a, Medicine b) {
                return a.getName().compareTo(b.getName());
            }
        });

        System.out.println("\nРезультат\n");
        System.out.println("Пациент: " + patient.fullName() + ", вес: " + patient.weight() + " кг");
        System.out.println("Вещество: " + substance + "\n");

        System.out.println("Препараты:");
        for (int i = 0; i < medicines.size(); i++) {
            Medicine m = medicines.get(i);
            System.out.println((i + 1) + ". " + m.getName() + " (" + m.getFormOfRelease() + ")");
            System.out.println("   Страна: " + m.getCountry());
            System.out.println("   Срок: " + m.getExpirationDate());
            System.out.println("   Состав: " + m.getSubstance());
            System.out.println("   Статус: " + m.getStatus());
            System.out.printf("   Дозировка: %.2f%n", m.calcDose(patient));
            System.out.println();
        }

        System.out.println("Исследования");
        for (Medicine m : medicines) {
            m.typeOfResearch(Research.toxicology);
        }

        System.out.println("\n Изменение статуса");
        for (Medicine m : medicines) {
            m.changeStatus(MedicineStatus.allowed);
            System.out.println(m.getName() + ": " + m.getStatus());
        }

        System.out.println("\n Обновление вещества ");
        Substance newSubstance = new Substance(substance.name(), 200.0);
        for (Medicine m : medicines) {
            m.updateSubstance(newSubstance);
            System.out.println(m.getName() + ": " + m.getSubstance());
        }

        sr.close();
    }
}