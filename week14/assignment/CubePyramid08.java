package week14.assignment;

import java.util.Scanner;

public class CubePyramid08 {
    static int squareArea(int s) {
        return s * s;
    }

    static int cubeVolume(int s) {
        return squareArea(s) * s;
    }

    static int cubeSurfaceArea(int s) {
        return 6 * squareArea(s);
    }

    static double squarePyramidVolume(int s, int h) {
        // 3.0 makes it a double division, so the result is not truncated
        return squareArea(s) * h / 3.0;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n=== CUBE & SQUARE PYRAMID CALCULATOR ===");
            System.out.println("1. Square area");
            System.out.println("2. Cube volume");
            System.out.println("3. Cube surface area");
            System.out.println("4. Square pyramid volume");
            System.out.println("0. Exit");
            System.out.print("Choose: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Side (s): ");
                    int s1 = sc.nextInt();
                    System.out.println("Square area = " + squareArea(s1));
                    break;
                case 2:
                    System.out.print("Side (s): ");
                    int s2 = sc.nextInt();
                    System.out.println("Cube volume = " + cubeVolume(s2));
                    break;
                case 3:
                    System.out.print("Side (s): ");
                    int s3 = sc.nextInt();
                    System.out.println("Cube surface area = " + cubeSurfaceArea(s3));
                    break;
                case 4:
                    System.out.print("Base side (s): ");
                    int s4 = sc.nextInt();
                    System.out.print("Height (h): ");
                    int h = sc.nextInt();
                    System.out.printf("Square pyramid volume = %.2f%n", squarePyramidVolume(s4, h));
                    break;
                case 0:
                    System.out.println("Thank you!");
                    break;
                default:
                    System.out.println("Choice not available");
            }
        } while (choice != 0);

        sc.close();
    }
}
