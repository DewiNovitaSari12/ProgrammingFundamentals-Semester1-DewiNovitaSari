package week15.meeting15teory;
import java.util.Scanner;

public class WorkingHours08 {

        public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Number of employees: ");
        int n = sc.nextInt();
        sc.nextLine();

        String[] names = new String[n];
        int[][] hours = new int[n][5];
        int[] dayTotal = new int[5];

        for (int e = 0; e < n; e++) {
            System.out.print("\nName of employee " + (e + 1) + ": ");
            names[e] = sc.nextLine();
            for (int d = 0; d < 5; d++) {
                System.out.print("  Hours on day " + (d + 1) + ": ");
                int h = sc.nextInt();
                while (h < 0 || h > 12) {
                    System.out.println("  Invalid hours, please try again!");
                    System.out.print("  Hours on day " + (d + 1) + ": ");
                    h = sc.nextInt();
                }
                hours[e][d] = h;
            }
            sc.nextLine();
        }

        System.out.println("\n===== EMPLOYEE SUMMARY =====");
        for (int e = 0; e < n; e++) {
            int total = 0;
            for (int d = 0; d < 5; d++) {
                total = total + hours[e][d];
                dayTotal[d] = dayTotal[d] + hours[e][d];
            }
            int max = findMaxHours(hours[e]);
            String status = determineOvertimeStatus(total);
            System.out.println(names[e] + ": total " + total + ", maximum " + max + ", " + status);
        }

        System.out.println("\n===== TOTAL PER DAY =====");
        int bestDay = 0;
        for (int d = 0; d < 5; d++) {
            System.out.println("Day " + (d + 1) + ": " + dayTotal[d]);
            if (dayTotal[d] > dayTotal[bestDay]) {
                bestDay = d;
            }
        }
        System.out.println("Day with the highest total: Day " + (bestDay + 1));
        sc.close();
    }



    // Function: find the highest hours worked in a single day
    static int findMaxHours(int[] hours) {
        int max = hours[0];
        for (int d = 1; d < 5; d++) {
            if (hours[d] > max) {
                max = hours[d];
            }
        }
        return max;
    }

    // Function: decide overtime status from the total hours
    static String determineOvertimeStatus(int total) {
        String status;
        if (total > 40) {
            status = "OVERTIME";
        } else {
            status = "NO OVERTIME";
        }
        return status;
    }
}
