package week15.meeting15teory;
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