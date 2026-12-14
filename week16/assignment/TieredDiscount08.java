package week16.assignment;

import java.util.Scanner;

public class TieredDiscount08 {
    // Applies 10% discount per stage and prints the price after each stage
    static double finalPrice(double price, int currentStage, int totalStages) {
        if (currentStage > totalStages) {       // Base Case: no more stages
            return price;
        } else {                                // Recursion Call
            double newPrice = price * 0.9;
            System.out.printf("Price after discount stage %d: Rp%.2f%n", currentStage, newPrice);
            return finalPrice(newPrice, currentStage + 1, totalStages);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the initial price: ");
        double price = sc.nextDouble();
        System.out.print("Enter the number of discount stages: ");
        int stages = sc.nextInt();

        System.out.println();
        double result = finalPrice(price, 1, stages);
        System.out.printf("%nFinal price: Rp%.2f%n", result);
        sc.close();
    }
}
