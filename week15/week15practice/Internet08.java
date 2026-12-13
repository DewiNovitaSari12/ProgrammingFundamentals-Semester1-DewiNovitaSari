package week15.week15practice;

 import java.util.Scanner; 
 
  public class Internet08 { 
      public static void main(String[] args) { 
          Scanner sc = new Scanner(System.in); 
          double[] testResults = new double[5]; 
          int failedCount = 0; 
   
          for (int i = 0; i < 5; i++) { 
              System.out.print("Test #" + (i + 1) + " (Mbps): "); 
              testResults[i] = sc.nextDouble(); 
              if (testResults[i] == 0) { 
                  failedCount++; 
              } 
          } 
   
            System.out.println("Failed tests          : " + failedCount); 
            double averageSpeed = calculateAverage(testResults, failedCount);
            System.out.println("Average speed (Mbps)  : " + averageSpeed);
            String status = determineStatus(averageSpeed);
            System.out.println("Status                : " + status);

            sc.close();
      } 
   //Calculate the average speed from the successful tests only (if all tests fail, the average is considered 0)
  public static double calculateAverage(double[] testResults, int failedCount) { 
     double total = 0; 
     int successCount = testResults.length - failedCount; 
  
     for (double value : testResults) { 
         total += value; 
     } 
  
     if (successCount == 0) { 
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
  