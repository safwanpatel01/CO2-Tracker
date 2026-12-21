package com.safwan.emissions;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        EmissionCalculator calculator = new EmissionCalculator();

        System.out.println("Student CO2 Emission Calculator");

        // Uni commute
        System.out.println("\nDaily Commute to University");
        System.out.print("How many days per week do you go to uni? ");
        int daysPerWeek = sc.nextInt();
        System.out.print("How many weeks in the semester (e.g., 14)? ");
        int weeksPerSemester = sc.nextInt();
        System.out.print("How many semesters per year (e.g., 2)? ");
        int semestersPerYear = sc.nextInt();

        int commuteMultiplier = 2 * daysPerWeek * weeksPerSemester * semestersPerYear;
        double[] commuteTotals = calculateTripEmission(sc, calculator, "uni commute", commuteMultiplier);

        // Trips home
        System.out.println("\nSemester Break Trips Home");
        System.out.print("How many round trips home during semester breaks per year? ");
        int tripsHome = sc.nextInt();

        int homeMultiplier = 2 * tripsHome;
        double[] homeTotals = calculateTripEmission(sc, calculator, "trip home", homeMultiplier);

        double totalCommuteKm = commuteTotals[0];
        double commuteCo2Kg = commuteTotals[1] / 1000.0;
        double totalHomeKm = homeTotals[0];
        double homeCo2Kg = homeTotals[1] / 1000.0;
        double totalCo2Kg = commuteCo2Kg + homeCo2Kg;

        System.out.println("\nYearly Summary:");
        System.out.printf("Commute to Uni: %.2f kg CO2 (%.1f km)\n", commuteCo2Kg, totalCommuteKm);
        System.out.printf("Trips Home:     %.2f kg CO2 (%.1f km)\n", homeCo2Kg, totalHomeKm);
        System.out.printf("TOTAL YEARLY:   %.2f kg CO2 (%.1f km)\n", totalCo2Kg, totalCommuteKm + totalHomeKm);

        sc.close();
    }
// Calculates total distance and CO2 across all different transports used in a trip
    private static double[] calculateTripEmission(
            Scanner scanner, EmissionCalculator calculator, String tripName, int roundTripMultiplier) {
        System.out.print("How many different transports do you use for one-way " + tripName + "? ");
        int numTransports = scanner.nextInt();

        double totalKm = 0.0;
        double totalCo2Grams = 0.0;

        for (int i = 1; i <= numTransports; i++) {
            System.out.println("\n  [Transport " + i + " of " + numTransports + "]");
            System.out.print("  Enter one-way distance for transport " + i + " (km): ");
            double oneWayKm = scanner.nextDouble();

            double yearlyKmForLeg = oneWayKm * roundTripMultiplier;
            double co2ForLeg = addTransport(scanner, calculator, yearlyKmForLeg);

            totalKm += yearlyKmForLeg;
            totalCo2Grams += co2ForLeg;
        }

        return new double[] { totalKm, totalCo2Grams };
    }
// Lets the user pick transport modes and returns its CO2 emission
    private static double addTransport(Scanner scanner, EmissionCalculator calculator, double distanceKm) {
        System.out.println("  Select mode of transport:");
        System.out.println("  1. Public Transport / Bike / Foot / Plane");
        System.out.println("  2. Car");
        System.out.print("  Choice (1 or 2): ");
        int choice = scanner.nextInt();

        if (choice == 1) {
            TransportType[] types = TransportType.values();
            for (int i = 0; i < types.length; i++) {
                System.out.println("  " + (i + 1) + ". " + types[i]);
            }
            System.out.print("  Select transport: ");
            int typeIndex = scanner.nextInt() - 1;
            return calculator.calculateForTransport(types[typeIndex], distanceKm);
        } else {
            CarModel[] cars = CarModel.values();
            for (int i = 0; i < cars.length; i++) {
                System.out.println("  " + (i + 1) + ". " + cars[i].getModelName());
            }
            System.out.print("  Select car model: ");
            int carIndex = scanner.nextInt() - 1;
            return calculator.calculateForCar(cars[carIndex], distanceKm);
        }
    }
}