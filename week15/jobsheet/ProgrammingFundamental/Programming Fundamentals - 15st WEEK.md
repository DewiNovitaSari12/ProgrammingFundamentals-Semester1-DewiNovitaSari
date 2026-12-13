* * *

> Name : Dewi Novita Sari
> 
> NIM : 264107020002
> 
> Class : TI-1I

* * *

<h1 style="text-align: center"> PRACTICE JOBSHEET
1D Arrays, 2D Arrays, and Functions — Session 15</h1>

* * *

<b>

## 1.1. Assignment 1 : Internet Speed Evaluation for One Customer

<font color=E11A45><b>Code:</b></font>
```
package week15.week15practice;

 import java.util.Scanner; 
 
  public class Internet08 { 
      public static void main(String[] args) { 
          Scanner sc = new Scanner(System.in); 
          double[] testResults = new double[5]; 
          int failedCount = 0; 
   
```
```
          for (int i = 0; i < 5; i++) { 
              System.out.print("Test #" + (i + 1) + " (Mbps): "); 
              testResults[i] = sc.nextDouble(); 
              if (testResults[i] == 0) { 
                  failedCount++; 
              } 
          } 
   
```
```
            System.out.println("Failed tests          : " + failedCount); 
            double averageSpeed = calculateAverage(testResults, failedCount);
            System.out.println("Average speed (Mbps)  : " + averageSpeed);
            String status = determineStatus(averageSpeed);
            System.out.println("Status                : " + status);

            sc.close();
      } 
```
```
   //Calculate the average speed from the successful tests only (if all tests fail, the average is considered 0)
  public static double calculateAverage(double[] testResults, int failedCount) { 
     double total = 0; 
     int successCount = testResults.length - failedCount; 
  
     for (double value : testResults) { 
         total += value; 
     } 
  
     if (successCount == 0) { 
```
```
          return 0; 
      } 
      return total / successCount; 
  } 
  public static String determineStatus(double average){
    String status;
    if(average >= 20){
        status = "ACCEPTABLE";
    }else {
        status = "UNACCEPTABLE";
    }
    return status;
  }
}
  
```


***

## 1.2. Assignment 2 : Work Hours Summary for Several Employees

<font color=E11A45><b>Code:</b></font>

```
package week15.week15practice;
import java.util.Scanner;

public class Employee08 {

    public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
        System.out.print("Input Number of employees: ");
        int numberOfEmployees = sc.nextInt();
```

```
        int[][] hours = new int[numberOfEmployees][5];
        int[] dayTotal = new int[5];

        for (int e = 0; e<numberOfEmployees; e++) {
            System.out.print("\nName of employee " + (e + 1) + ": ");
            String name = sc.nextLine();
            int totalHours = 0;
            for (int d = 0; d < 5; d++) {
                System.out.print("  Working hours for day " + (d + 1) + ": ");
```
```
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
```
```
                dayTotal[d] = dayTotal[d]+h;
                    sc.close();
            }
            int max = findMaxHours(hours[e]);
            String status = determineOvertimeStatus(totalHours);
            System.out.println("Name: " + name);
            System.out.println("Total hours: " + totalHours);
            System.out.println("Maximum hours in a day: " + max);
            System.out.println("Overtime Status: " + status);
        }
```
        
```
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
```
```
    static int findMaxHours(int[] workhours) {
        int max = workhours[0];
        for (int i = 1; i < workhours.length; i++) {
            if (workhours[i] > max) {
                max = workhours[i];
            }
        }
        return max;
    }
```
```
    public static String determineOvertimeStatus(int totalHours) {
        String status;
        if (totalHours > 40) {
            return status = "OVERTIME";
        } else {
            return status = "NO OVERTIME";
        }
    }
}

```


***
## 1.3. Assignment 3 : Student Grade Summary Using Functions

<font color=E11A45><b>Code:</b></font>

```
package week15.week15practice;
import java.util.Scanner;

public class StudentGrades08 {
        public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int studentCount = 0, passCount = 0, failCount = 0;
        char again;

        do {
            System.out.print("\nStudent name: ");
            String name = sc.nextLine();

            double quiz = inputScore(sc, "Quiz score         : ");
            double midterm = inputScore(sc, "Midterm Exam score : ");
            double finalExam = inputScore(sc, "Final Exam score   : ");

```
```
            double totalAssignment = 0;
            for (int i = 1; i <= 5; i++) {
                totalAssignment = totalAssignment + inputScore(sc, "Assignment " + i + " score : ");
            }
            double avgAssignment = totalAssignment / 5;

            double fs = calculateFinalScore(quiz, midterm, finalExam, avgAssignment);
            String status = determineStatus(fs);
            System.out.printf("%s -> FS = %.2f, %s%n", name, fs, status);

            studentCount++;
            if (status.equals("PASS")) {
```
```
                passCount++;
            } else {
                failCount++;
            }

            System.out.print("Add another student? (y/n): ");
            again = sc.next().charAt(0);
            sc.nextLine();
        } while (again == 'y' || again == 'Y');

        System.out.println("\n===== CLASS SUMMARY =====");
        System.out.println("Number of students : " + studentCount);
        System.out.println("Passed             : " + passCount);
        System.out.println("Failed             : " + failCount);
        sc.close();
    }
```

```
    // Function: FS = 35% Quiz + 15% Midterm + 30% Final + 20% average Assignment
    static double calculateFinalScore(double quiz, double midterm, double finalExam, double avgAssignment) {
        double fs = 0.35 * quiz + 0.15 * midterm + 0.30 * finalExam + 0.20 * avgAssignment;
        return fs;
    }

    // Function: PASS if FS > 50, otherwise FAIL
    static String determineStatus(double fs) {
        String status;
        if (fs > 50) {
            status = "PASS";
        } else {
            status = "FAIL";
        }
        return status;
    }
```

```
    // Function: read one score, ask again until it is between 0 and 100
    static double inputScore(Scanner sc, String label) {
        System.out.print(label);
        double score = sc.nextDouble();
        while (score < 0 || score > 100) {
            System.out.println("Invalid score, please try again!");
            System.out.print(label);
            score = sc.nextDouble();
        }
        return score;
    }

}
```

