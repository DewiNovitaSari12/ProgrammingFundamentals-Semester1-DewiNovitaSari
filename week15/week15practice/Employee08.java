package week15.week15practice;
import java.util.Scanner;

public class Employee08 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Scanner scl = new Scanner(System.in);
        System.out.print("Input Number of employees: ");
        int numberOfEmployees = sc.nextInt();

        int[][] hours = new int[numberOfEmployees][5];
        int[] dayTotal = new int[5];

        for (int e = 0; e<numberOfEmployees; e++) {
            System.out.print("\nName of employee " + (e + 1) + ": ");
            String name = scl.nextLine();
            int totalHours = 0;
            for (int d = 0; d < 5; d++) {
                System.out.print("  Working hours for day " + (d + 1) + ": ");
                int h =0;
                while(true){
                    h = sc.nextInt();
                    if(h < 0 || h > 12){
                        System.out.println("  Invalid hours, please try again!");
                    }else{
                        break;
                    }
                }
                hours[e][d] = h;
                totalHours = totalHours+h;
                dayTotal[d] = dayTotal[d]+h;
    
            }
            int max = findMaxHours(hours[e]);
            String status = determineOvertimeStatus(totalHours);
            System.out.println("Name: " + name);
            System.out.println("Total hours: " + totalHours);
            System.out.println("Maximum hours in a day: " + max);
            System.out.println("Overtime Status: " + status);
        }
        
        // print day total
        for (int d = 0; d < 5; d++) {
            System.out.println("Total work hours for day " + (d + 1) + ": " + dayTotal[d]);
        }
        //print highest total day
        int max= dayTotal[0];
        int idxMax=0;
        for(int j=1;j<5;j++){
            if(dayTotal[j]>max){
                max=dayTotal[j];
                idxMax=j;
            }
            
        }
        System.out.println("Max hours from all employees:" + max + " at day: " + (idxMax + 1));
    }
    static int findMaxHours(int[] workhours) {
        int max = workhours[0];
        for (int i = 1; i < workhours.length; i++) {
            if (workhours[i] > max) {
                max = workhours[i];
            }
        }
        return max;
    }
    public static String determineOvertimeStatus(int totalHours) {
        String status;
        if (totalHours > 40) {
            return status = "OVERTIME";
        } else {
            return status = "NO OVERTIME";
        }
        
    }
}
