package week14.experiment5;

import java.util.Scanner;

public class CuboidCalculator08 {
    static int calculateArea(int length, int width) {
        int area = length * width;
        return area;
    }

    static int calculateVolume(int height, int a, int b) {
        int volume = calculateArea(a, b) * height;
        return volume;
    }

    // Question 4: surface area = 2 x (top + front + side)
    static int calculateCuboidSurfaceArea(int length, int width, int height) {
        return 2 * (calculateArea(length, width)
                  + calculateArea(length, height)
                  + calculateArea(width, height));
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int length, width, height, area, volume;

        System.out.println("Enter the length");
        length = input.nextInt();

        System.out.println("Enter the width");
        width = input.nextInt();

        System.out.println("Enter the height");
        height = input.nextInt();

        area = calculateArea(length, width);
        System.out.println("The area of the rectangle is " + area);

        volume = calculateVolume(height, length, width);
        System.out.println("The volume of the cuboid is " + volume);

        // Question 4: three cuboids of different sizes
        System.out.println();
        for (int i = 1; i <= 3; i++) {
            System.out.println("Cuboid " + i);
            System.out.print("  Length: ");
            int l = input.nextInt();
            System.out.print("  Width : ");
            int w = input.nextInt();
            System.out.print("  Height: ");
            int h = input.nextInt();
            System.out.println("  Surface area: " + calculateCuboidSurfaceArea(l, w, h));
            System.out.println("  Volume      : " + calculateVolume(h, l, w));
        }
        input.close();
    }
}
