package week13.experiment2;

import java.util.Scanner;

public class CinemawithScanner08 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int row, col;
        String name;
        int menu;
        String[][] audience = new String[4][2];

        do {
            System.out.println("Menu:(1) input (2) Output (3) Exit");
            System.out.print("Input menu: ");
            menu = sc.nextInt();
            sc.nextLine();

            switch (menu) {
                case 1:
                    System.out.println("Input Data");
                    System.out.print("Enter name: ");
                    name = sc.nextLine();
                    System.out.print("Enter row: ");
                    row = sc.nextInt();
                    System.out.print("Enter Column: ");
                    col = sc.nextInt();
                    sc.nextLine();

                    if (row > 0 && row <= audience.length
                            && col > 0 && col <= audience[0].length) {
                        audience[row - 1][col - 1] = name;
                    } else {
                        System.out.println("invalid row and/or coll");
                    }
                    break;

                case 2:
                    System.out.println("Output data");
                    for (String[] baris : audience) {
                        for (String nama : baris) {
                            if(nama!=null)
                                System.out.print(nama + " ");
                            else
                                System.out.print(" **** ");
                        }
                        System.out.println();
                    }
                    break;

                case 3:
                    System.out.println("Bye..");
                    break;

                default:
                    System.out.println("not valid");
            }
        } while (menu != 3);

        sc.close();
    }
}
