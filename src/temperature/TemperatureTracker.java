package temperature;


import java.util.ArrayList;
import java.util.Scanner;

/**
 * TemperatureTracker.java
 * A program to store and analyze weekly temperature data using ArrayLists.
 */
public class TemperatureTracker {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        ArrayList<String> days = new ArrayList<>();
        ArrayList<Double> temperatures = new ArrayList<>();

        // Data Entry Phase
        System.out.println("Please enter the daily average temperatures for the week.");
        for (int i = 0; i < 7; i++) {
            System.out.print("Enter day (e.g., Monday): ");
            days.add(input.next());
            System.out.print("Enter average temperature: ");
            temperatures.add(input.nextDouble());
        }

        // Query Logic Phase
        System.out.print("\nEnter a day of the week to see the temp, or type 'week' for the full report: ");
        String query = input.next();

        if (query.equalsIgnoreCase("week")) {
            double sum = 0;
            System.out.println("\n--- Weekly Temperature Report ---");
            for (int i = 0; i < days.size(); i++) {
                System.out.println(days.get(i) + ": " + temperatures.get(i) + "°");
                sum += temperatures.get(i);
            }
            System.out.printf("Weekly Average: %.2f°\n", (sum / 7));
        } else {
            boolean found = false;
            for (int i = 0; i < days.size(); i++) {
                if (days.get(i).equalsIgnoreCase(query)) {
                    System.out.println("Result: " + days.get(i) + " was " + temperatures.get(i) + "°");
                    found = true;
                    break;
                }
            }
            if (!found) {
                System.out.println("Error: Day not recognized.");
            }
        }
        input.close();
    }
}