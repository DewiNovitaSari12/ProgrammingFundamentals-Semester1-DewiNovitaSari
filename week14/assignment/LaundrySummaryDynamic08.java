package week14.assignment;

import java.util.Scanner;

public class LaundrySummaryDynamic08 {
    static Scanner sc = new Scanner(System.in);

    static void inputServices(String[] services, int[] pricePerKg) {
        for (int i = 0; i < services.length; i++) {
            System.out.print("Name of service " + (i + 1) + ": ");
            services[i] = sc.nextLine();
            System.out.print("Price per kg of " + services[i] + ": ");
            pricePerKg[i] = sc.nextInt();
            sc.nextLine(); // clear the Enter key
        }
    }

    static void inputData(int[][] data, String[] services) {
        for (int i = 0; i < data.length; i++) {
            System.out.println("Service: " + services[i]);
            for (int j = 0; j < data[i].length; j++) {
                System.out.print("  Day " + (j + 1) + " (kg): ");
                data[i][j] = sc.nextInt();
            }
        }
    }

    static void displayTable(int[][] data, String[] services, int[] pricePerKg) {
        System.out.println("\n=== LAUNDRY DATA (kg) ===");
        System.out.printf("%-12s %-9s", "Service", "Price/kg");
        for (int j = 0; j < data[0].length; j++) {
            System.out.printf("%7s", "Day " + (j + 1));
        }
        System.out.println();
        for (int i = 0; i < data.length; i++) {
            System.out.printf("%-12s Rp%-7d", services[i], pricePerKg[i]);
            for (int j = 0; j < data[i].length; j++) {
                System.out.printf("%7d", data[i][j]);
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

    static void displayHighestService(int[][] data, String[] services) {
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

    static void displayIncome(int[][] data, String[] services, int[] pricePerKg) {
        System.out.println("\n=== INCOME PER SERVICE ===");
        long totalIncome = 0;
        for (int i = 0; i < data.length; i++) {
            long income = (long) totalPerService(data, i) * pricePerKg[i];
            totalIncome += income;
            System.out.printf("%-12s : %3d kg x Rp%,d = Rp%,d%n",
                    services[i], totalPerService(data, i), pricePerKg[i], income);
        }
        System.out.printf("Total income : Rp%,d%n", totalIncome);
    }

    public static void main(String[] args) {
        System.out.print("Number of services: ");
        int numServices = sc.nextInt();
        System.out.print("Number of days: ");
        int numDays = sc.nextInt();
        sc.nextLine(); // clear the Enter key

        String[] services = new String[numServices];
        int[] pricePerKg = new int[numServices];
        int[][] data = new int[numServices][numDays];

        inputServices(services, pricePerKg);
        inputData(data, services);
        displayTable(data, services, pricePerKg);

        System.out.println("\n=== TOTAL PER SERVICE ===");
        for (int i = 0; i < numServices; i++) {
            System.out.println(services[i] + ": " + totalPerService(data, i) + " kg");
        }

        displayHighestService(data, services);
        System.out.println("Busiest day: Day " + (busiestDay(data) + 1));
        displayIncome(data, services, pricePerKg);
        sc.close();
    }
}
