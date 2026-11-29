package week13.assignment;
import java.util.Scanner;
public class Survey08 {
    public static void main(String[] args) {
        int numRespondents = 10;
        int numQuestions = 6;
        String[] question = {
            "How satisfied are you with our service speed?","How Friendly is our Staff?",
             "How clean our place","How fair is our price?", "How easy is it to contact us?", "how likely are you to recommend us to other"
        };

        
        Scanner sc = new Scanner(System.in);
        int[][] survey = new int[numRespondents][numQuestions];
        // store the survey result
        for (int i = 0; i < numRespondents;i++){
            System.out.println("Respondent"+ (i+ 1));
            for (int j = 0; j< numQuestions; j++){
                int answer;
                do {
                    System.out.print("  Q" + (j + 1) + ". " + question[j] + " (1-5): ");
                    answer = sc.nextInt();
                    if (answer < 1 || answer > 5) {
                        System.out.println("  Invalid answer! Please enter a number from 1 to 5.");
                    }
                } while (answer < 1 || answer > 5);
                survey[i][j] = answer;
            }
        }
        // average score respondent(row)
        System.out.println("\n=== Average per Respondent ===");
        for (int i = 0; i < numRespondents; i++){
            int total = 0;
            for (int j = 0; j< numQuestions; j++){
                total += survey [i][j];
            }
            double average = (double) total/numQuestions;
            System.out.printf("Respondent %d: %.2f%n", i + 1, average);
        }
        // average score question (column)
        System.out.println("\n=== Average per Question ===");
        for (int j =0; j < numQuestions; j++){
            int total = 0;
            for (int i = 0; i < numRespondents; i++){
                total += survey [i][j];
            }
            double average = (double) total / numRespondents;
            System.out.printf("Q%d. %s : %.2f%n", j + 1, question[j], average);

        }
        // all average score
        int grandTotal = 0;
        for (int i = 0;i < numRespondents; i++){
            for (int j = 0; j < numQuestions; j++){
                grandTotal += survey [i][j];
            }
             double allAverage = (double) grandTotal / (numRespondents * numQuestions);

             System.out.println("\n=== Overall Result ===");
             System.out.printf("Overall customer satisfaction score: %.2f out of 5%n", allAverage);
             System.out.println("(average of all answers from " + numRespondents+ " respondents for " + numQuestions + " questions)");

            sc.close();
        }
    }
}