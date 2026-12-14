package week14.assignment;

import java.util.Scanner;

public class WasteBank08 {
    static Scanner sc = new Scanner(System.in);

    static double[] inputDeposits(int n) {
        double[] deposits = new double[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Deposit weight of customer " + (i + 1) + " (kg): ");
            deposits[i] = sc.nextDouble();
        }
        return deposits;
    }

    static void displayDeposits(double[] deposits) {
        System.out.println("\n=== Deposit List ===");
        for (int i = 0; i < deposits.length; i++) {
            System.out.println("Customer " + (i + 1) + ": " + deposits[i] + " kg");
        }
    }

    static double totalDeposits(double[] deposits) {
        double total = 0;
        for (double weight : deposits) {
            total += weight;
        }
        return total;
    }

    static double calculateBalance(double weight, double pricePerKg) {
        return weight * pricePerKg;
    }

    static int topDepositor(double[] deposits) {
        int topIndex = 0;
        for (int i = 1; i < deposits.length; i++) {
            if (deposits[i] > deposits[topIndex]) {
                topIndex = i;
            }
        }
        return topIndex;
    }

    public static void main(String[] args) {
        final double PRICE_PER_KG = 3000;

        System.out.print("Number of customers (N): ");
        int n = sc.nextInt();

        double[] deposits = inputDeposits(n);
        displayDeposits(deposits);

        System.out.println("\n=== Balance per Customer (Rp3,000/kg) ===");
        for (int i = 0; i < deposits.length; i++) {
            System.out.printf("Customer %d: Rp%,.0f%n", (i + 1), calculateBalance(deposits[i], PRICE_PER_KG));
        }

        double total = totalDeposits(deposits);
        System.out.println("\nTotal deposits: " + total + " kg");
        System.out.printf("Total balance : Rp%,.0f%n", calculateBalance(total, PRICE_PER_KG));

        int top = topDepositor(deposits);
        System.out.println("Top depositor : Customer " + (top + 1) + " (" + deposits[top] + " kg)");
        sc.close();
    }
}
