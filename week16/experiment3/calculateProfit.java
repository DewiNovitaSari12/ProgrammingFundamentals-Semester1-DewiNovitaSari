package week16.experiment3;

import java.util.Scanner;

public class calculateProfit {
    static double calculateProfit(double balance, int years) {
        if (years == 0) {           // Base Case
            return (balance);
        } else {                    // Recursion Call
            return (1.11 * calculateProfit(balance, years - 1));
        }
    }

    // Question 4: the profit percentage is now a parameter
    static double calculateProfit(double balance, int years, double profitPercent) {
        if (years == 0) {
            return (balance);
        } else {
            return ((1 + profitPercent / 100) * calculateProfit(balance, years - 1, profitPercent));
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double initialBalance;
        int years;

        System.out.print("Initial balance amount: ");
        initialBalance = sc.nextInt();
        System.out.print("Investment duration (years): ");
        years = sc.nextInt();

        System.out.print("Balance after " + years + " years: ");
        System.out.println(calculateProfit(initialBalance, years));

        // Question 3
        System.out.println("\ncalculateProfit(100000, 0) = " + calculateProfit(100000, 0));
        System.out.println("calculateProfit(100000, 1) = " + calculateProfit(100000, 1));

        // Question 4
        System.out.printf("%nProfit 5%%, 3 years : Rp%,.2f%n", calculateProfit(100000, 3, 5));
        System.out.printf("Profit 10%%, 3 years: Rp%,.2f%n", calculateProfit(100000, 3, 10));
        sc.close();
    }
}
