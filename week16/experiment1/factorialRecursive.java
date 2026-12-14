package week16.experiment1;

public class factorialRecursive {
    static int factorialRecursive(int n) {
        if (n == 0) {               // Base Case
            return (1);
        } else {                    // Recursion Call
            return (n * factorialRecursive(n - 1));
        }
    }

    static int factorialIterative(int n) {
        int factor = 1;
        for (int i = n; i >= 1; i--) {
            factor = factor * i;
        }
        return factor;
    }

    public static void main(String[] args) {
        System.out.println(factorialRecursive(5));
        System.out.println(factorialIterative(5));

        // Question 2: compare both functions for n = 0, 1, 5
        System.out.println();
        int[] tests = {0, 1, 5};
        for (int n : tests) {
            System.out.println("n = " + n + " -> recursive: " + factorialRecursive(n)
                    + ", iterative: " + factorialIterative(n));
        }

        // Question 3: check the trace of factorialRecursive(4)
        System.out.println("factorialRecursive(4) = " + factorialRecursive(4));
    }
}
