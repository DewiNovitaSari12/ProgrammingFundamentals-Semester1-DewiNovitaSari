package week14.experiment5;
import java.util.Scanner;

public class CuboidCalculator08{
    public static void main(String[]args){
        Scanner input = new Scanner(System.in);
        int length, width, height, area, volume;
        System.out.print("Enter the length of the cuboid: ");
        length = input.nextInt();
        System.out.print("Enter the width of the cuboid: ");
        width = input.nextInt();
        System.out.print("Enter the height of the cuboid: ");
        height = input.nextInt();

        area = 2 * (length * width + length * height + width * height);
        volume = length * width * height;

        System.out.println("Surface Area of the Cuboid: " + area);
        System.out.println("Volume of the Cuboid: " + volume);
    }
    
}
