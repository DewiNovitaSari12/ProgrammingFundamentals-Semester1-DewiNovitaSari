package week14.assignment;

import java.util.Scanner;

public class LaundrySummary08 {
    static Scanner sc = new Scanner(System.in);
    static String[] services = {"Wash & Dry", "Wash & Iron", "Iron Only", "Express"};
    static int[] pricePerKg = {6000, 8000, 5000, 12000};
    static String[] days = {"Mon", "Tue", "Wed", "Thu", "Fri", "Sat"};

    static void inputData(int[][] data) {
        for (int i = 0; i < services.length; i++) {
            System.out.println("Service: " + services[i]);
            for (int j = 0; j < days.length; j++) {
                System.out.print("  " + days[j] + " (kg): ");
                data[i][j] = sc.nextInt();
            }
        }
    }

    static void displayTable(int[][] data) {
        System.out.println("\n=== LAUNDRY DATA (kg) ===");
        System.out.printf("%-12s %-9s", "Service", "Price/kg");
        for (String day : days) {
            System.out.printf("%5s", day);
        }
        System.out.println();
        for (int i = 0; i < services.length; i++) {
            System.out.printf("%-12s Rp%-7d", services[i], pricePerKg[i]);
            for (int j = 0; j < days.length; j++) {
                System.out.printf("%5d", data[i][j]);
            }
            System.out.println();
        }
    }

    static int totalPerService(int[][] data, int serviceIndex) {
        int total = 0;
        for (int j = 0; j < data[serviceIndex].length; j++) {
            total += data[serviceIndex][j];
        }
        return total;
    }

    static void displayHighestService(int[][] data) {
        int maxIndex = 0;
        for (int i = 1; i < data.length; i++) {
            if (totalPerService(data, i) > totalPerService(data, maxIndex)) {
                maxIndex = i;
            }
        }
        System.out.println("\nService with the highest total weight: "
                + services[maxIndex] + " (" + totalPerService(data, maxIndex) + " kg)");
    }

    static int busiestDay(int[][] data) {
        int busiest = 0;
        int maxTotal = 0;
        for (int j = 0; j < data[0].length; j++) {
            int dayTotal = 0;
            for (int i = 0; i < data.length; i++) {
                dayTotal += data[i][j];
            }
            if (dayTotal > maxTotal) {
                maxTotal = dayTotal;
                busiest = j;
            }
        }
        return busiest;
    }

    static void displayIncome(int[][] data) {
        System.out.println("\n=== INCOME PER SERVICE (6 days) ===");
        long totalIncome = 0;
        for (int i = 0; i < services.length; i++) {
            long income = (long) totalPerService(data, i) * pricePerKg[i];
            totalIncome += income;
            System.out.printf("%-12s : %3d kg x Rp%,d = Rp%,d%n",
                    services[i], totalPerService(data, i), pricePerKg[i], income);
        }
        System.out.printf("Total income : Rp%,d%n", totalIncome);
    }

    public static void main(String[] args) {
        int[][] data = new int[services.length][days.length];

        inputData(data);
        displayTable(data);

        System.out.println("\n=== TOTAL PER SERVICE ===");
        for (int i = 0; i < services.length; i++) {
            System.out.println(services[i] + ": " + totalPerService(data, i) + " kg");
        }

        displayHighestService(data);
        System.out.println("Busiest day: " + days[busiestDay(data)]);
        displayIncome(data);
        sc.close();
    }
}
