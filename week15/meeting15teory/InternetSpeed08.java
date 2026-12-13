package week15.meeting15teory;
import java.util.Scanner;

public class InternetSpeed08 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double[] speeds = new double[5];
        int failedCount = 0;
        double average;
        String status;

        for (int i = 0; i < 5; i++) {
            System.out.print("Enter speed of test " + (i + 1) + " (Mbps): ");
            speeds[i] = sc.nextDouble();
        }

        for (int i = 0; i < 5; i++) {
            if (speeds[i] == 0) {
                failedCount++;
            }
        }

        average = calculateAverage(speeds, failedCount);
        status = determineStatus(average);

        System.out.println(" Failed tests           : " + failedCount);
        System.out.printf("  Average (successful)   : %.1f Mbps%n", average);
        System.out.println(" Status                 : " + status);
        sc.close();
    }

    
    // Function: calculate the average speed of the successful tests only
    static double calculateAverage(double[] speeds, int failedCount) {
        double total = 0, avg;
        int successCount;
        for (int i = 0; i < 5; i++) {
            total = total + speeds[i];
        }
        successCount = 5 - failedCount;
        if (successCount == 0) {
            avg = 0;
        } else {
            avg = total / successCount;
        }
        return avg;
    }

    // Function: decide the status from the average
    static String determineStatus(double average) {
        String status;
        if (average >= 20) {
            status = "ACCEPTABLE";
        } else {
            status = "NOT ACCEPTABLE";
        }
        return status;
    }

}
