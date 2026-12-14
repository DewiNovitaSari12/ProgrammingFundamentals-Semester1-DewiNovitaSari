package week16.assignment;

import java.util.Scanner;

public class SumEven08 {
    // Recursive: sum of the first n even numbers
    static int sumEvenRecursive(int n) {
        if (n == 0) {
            return 0;
        } else {
            return 2 * n + sumEvenRecursive(n - 1);
        }
    }

    // Recursive: prints "2 + 4 + ... + 2n"
    static String seriesRecursive(int n) {
        if (n == 1) {
            return "2";
        } else {
            return seriesRecursive(n - 1) + " + " + (2 * n);
        }
    }

    // Iterative: sum of the first n even numbers
    static int sumEvenIterative(int n) {
        int total = 0;
        for (int i = 1; i <= n; i++) {
            total += 2 * i;
        }
        return total;
    }

    // Iterative: prints "2 + 4 + ... + 2n"
    static String seriesIterative(int n) {
        String series = "";
        for (int i = 1; i <= n; i++) {
            series += (2 * i);
            if (i < n) {
                series += " + ";
            }
        }
        return series;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter N: ");
        int n = sc.nextInt();

        int recursive = sumEvenRecursive(n);
        int iterative = sumEvenIterative(n);

        System.out.println("\nRecursive:");
        System.out.println(seriesRecursive(n) + " = " + recursive);
        System.out.println("\nIterative:");
        System.out.println(seriesIterative(n) + " = " + iterative);

        System.out.println();
        if (recursive == iterative) {
            System.out.println("Both functions give the same result.");
        } else {
            System.out.println("The results are different!");
        }
        sc.close();
    }
}
