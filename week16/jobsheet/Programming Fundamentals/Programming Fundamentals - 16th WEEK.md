***
> Name : Dewi Novita Sari
> 
> NIM	: 264107020002
> 
> Class : TI-1I
* * *
<h2 style="text-align: center"> JOBSHEET 14 
Recursive Functions </h2>

***
<br>

## Experiment 1: Factorial Function Using Recursion and Iteration

```java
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
```

<font color=557945><b>Output:</b></font>

```
120
120

n = 0 -> recursive: 1, iterative: 1
n = 1 -> recursive: 1, iterative: 1
n = 5 -> recursive: 120, iterative: 120
factorialRecursive(4) = 24
```

The first two lines (`120` and `120`) are the result of steps 1–5. The other lines are added to answer the questions.

<font color=E11A45><b>Question:</b></font>
1. What is a recursive function? Point out the Base Case and the Recursion Call in the `factorialRecursive()` function, and explain the purpose of each.
2. Run the program with n = 0, 1, and 5. Compare the results of `factorialRecursive()` and `factorialIterative()`. Explain the difference in the execution flow of the two functions.
3. Without running the program, write out the trace of the expansion phase and the substitution phase for the call `factorialRecursive(4)`. Then run the program to check your result.
4. Change the Recursion Call from `factorialRecursive(n-1)` to `factorialRecursive(n+1)`, then run the program with n = 5. Explain why a `StackOverflowError` occurs, and fix the program code.

<font color=FF9C4C><b>Answer:</b></font>

1. A **recursive function** is a function that **calls itself**. It solves a big problem by turning it into a smaller version of the same problem, again and again, until the problem is so small that the answer is already known. It's like a set of Russian dolls: you keep opening a smaller doll until you reach the smallest one, which can't be opened.

- **Base Case:**
```java
if (n == 0) {
    return (1);
}
```
This is the **stopping point**. When `n` is 0, the function stops calling itself and just gives back `1` (because 0! = 1). Without it, the function would never stop.

- **Recursion Call:**
```java
return (n * factorialRecursive(n - 1));
```
This is where the function **calls itself** with a smaller number (`n - 1`). Every call moves one step closer to the Base Case, because n! = n × (n−1)!.

2. Results (see the output above):

| n | factorialRecursive() | factorialIterative() |
|---|---|---|
| 0 | 1 | 1 |
| 1 | 1 | 1 |
| 5 | 120 | 120 |

The results are **the same**, but the way they work is different:
- **Recursive:** the function calls itself again and again (5 → 4 → 3 → 2 → 1 → 0). Every call **waits** for the next one to finish. When n reaches 0, the answers are sent back one by one and multiplied. For n = 5, there are 6 function calls.
- **Iterative:** there is only **one** function call. A `for` loop multiplies `factor` by 5, 4, 3, 2, 1 in order, and then returns the result. For n = 0, the loop doesn't run at all, so it returns 1 right away.

3. Trace of `factorialRecursive(4)`:

**Expansion phase** (the function keeps calling itself until the Base Case):
```
factorialRecursive(4) = 4 * factorialRecursive(3)
factorialRecursive(3) = 3 * factorialRecursive(2)
factorialRecursive(2) = 2 * factorialRecursive(1)
factorialRecursive(1) = 1 * factorialRecursive(0)
factorialRecursive(0) = 1          <- Base Case (n = 0)
```
**Substitution phase** (the answers are sent back up and multiplied):
```
factorialRecursive(1) = 1 * 1  = 1
factorialRecursive(2) = 2 * 1  = 2
factorialRecursive(3) = 3 * 2  = 6
factorialRecursive(4) = 4 * 6  = 24
```
So the result is **24**. The program shows `factorialRecursive(4) = 24`, so my trace is correct ✔.

4. Error after changing it to `factorialRecursive(n + 1)`:
```
Exception in thread "main" java.lang.StackOverflowError
	at F.factorialRecursive(F.java:3)
	at F.factorialRecursive(F.java:3)
	at F.factorialRecursive(F.java:3)
	...
```
With `n + 1`, the number gets **bigger** each time: 5 → 6 → 7 → 8 → … It never reaches 0, so the Base Case never runs and the function calls itself forever. Every call that is still waiting is saved in a part of memory called the **stack**. The stack has a limit, so after thousands of calls it becomes full, and Java stops the program with `StackOverflowError`. It's like stacking plates forever: at some point the stack falls over.

To fix it, change it back to `n - 1`, so the number goes **down** to 0 and the Base Case can stop the recursion:
```java
return (n * factorialRecursive(n - 1));
```

***
## Experiment 2: Power Function Using Recursion

```java
package week16.experiment2;

import java.util.Scanner;

public class calculatePower {
    static int calculatePower(int x, int y) {
        if (y == 0) {               // Base Case
            return (1);
        } else {                    // Recursion Call
            return (x * calculatePower(x, y - 1));
        }
    }

    // Question 3: builds the series, for example 2x2x2x2x2x1
    static String powerSeries(int x, int y) {
        if (y == 0) {
            return "1";
        } else {
            return x + "x" + powerSeries(x, y - 1);
        }
    }

    // Question 4: the same calculation with a loop
    static int calculatePowerIterative(int x, int y) {
        int result = 1;
        for (int i = 1; i <= y; i++) {
            result = result * x;
        }
        return result;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int number, exponent;

        System.out.print("Number to calculate: ");
        number = sc.nextInt();
        System.out.print("Exponent: ");
        exponent = sc.nextInt();

        System.out.println(calculatePower(number, exponent));
        System.out.println(powerSeries(number, exponent) + " = " + calculatePower(number, exponent));
        System.out.println("Recursive: " + calculatePower(number, exponent));
        System.out.println("Iterative: " + calculatePowerIterative(number, exponent));
        sc.close();
    }
}
```

<font color=557945><b>Output:</b></font>

```
Number to calculate: 2
Exponent: 5
32
2x2x2x2x2x1 = 32
Recursive: 32
Iterative: 32
```

<font color=E11A45><b>Question:</b></font>
1. In Experiment2, explain when the recursive calls of the `calculatePower()` function stop. Point out the Base Case and the Recursion Call in this function.
2. Predict the results of the calls `calculatePower(5,0)` and `calculatePower(0,5)`, then run the program to check your answers. Explain the results.
3. Add program code to print the power calculation series. Example: `calculatePower(2,5)` prints `2x2x2x2x2x1 = 32`.
4. Create a function `calculatePowerIterative()` for comparison. Test both functions using the same input and compare the results.

<font color=FF9C4C><b>Answer:</b></font>

1. The recursive calls **stop when the exponent `y` becomes 0**. Every call makes `y` smaller by 1, so it always reaches 0 at some point.
- **Base Case:**
```java
if (y == 0) {
    return (1);
}
```
Any number to the power of 0 is 1, so the function stops and returns 1.
- **Recursion Call:**
```java
return (x * calculatePower(x, y - 1));
```
The function multiplies `x` with the result of the same function, but with the exponent minus 1, because x<sup>y</sup> = x × x<sup>y−1</sup>.

2. My prediction: `calculatePower(5,0)` = **1** and `calculatePower(0,5)` = **0**.

Output of `calculatePower(5,0)`:
```
Number to calculate: 5
Exponent: 0
1
1 = 1
Recursive: 1
Iterative: 1
```

Output of `calculatePower(0,5)`:
```
Number to calculate: 0
Exponent: 5
0
0x0x0x0x0x1 = 0
Recursive: 0
Iterative: 0
```

Both predictions are correct ✔.
- `calculatePower(5,0)`: `y` is already 0, so the Base Case runs right away and returns 1. There is no recursion at all.
- `calculatePower(0,5)`: the function calls itself 5 times and the result is 0 × 0 × 0 × 0 × 0 × 1. Anything multiplied by 0 is 0, so the result is 0.

3. I added a recursive function that builds the series as a String. It uses the same Base Case and the same Recursion Call idea:
```java
static String powerSeries(int x, int y) {
    if (y == 0) {
        return "1";
    } else {
        return x + "x" + powerSeries(x, y - 1);
    }
}
```
In main:
```java
System.out.println(powerSeries(number, exponent) + " = " + calculatePower(number, exponent));
```
For input 2 and 5, it prints `2x2x2x2x2x1 = 32` (see the output above). Each call adds `"2x"` in front, and the Base Case adds the last `"1"`.

4. The iterative function:
```java
static int calculatePowerIterative(int x, int y) {
    int result = 1;
    for (int i = 1; i <= y; i++) {
        result = result * x;
    }
    return result;
}
```
With the same input (2 and 5), both give **32** (`Recursive: 32` and `Iterative: 32`). They also give the same results for (5, 0) → 1 and (0, 5) → 0. The answers are the same, but the recursive one calls itself `y + 1` times, while the iterative one uses **one** call and a loop. The iterative version uses less memory, and the recursive version is closer to the math formula.

***
## Experiment 3: Investment Balance Calculation Using Recursion

```java
package week16.experiment3;

import java.util.Scanner;

public class calculateProfit {
    static double calculateProfit(double balance, int years) {
        if (years == 0) {           // Base Case
            return (balance);
        } else {                    // Recursion Call
            return (1.11 * calculateProfit(balance, years - 1));
        }
    }

    // Question 4: the profit percentage is now a parameter
    static double calculateProfit(double balance, int years, double profitPercent) {
        if (years == 0) {
            return (balance);
        } else {
            return ((1 + profitPercent / 100) * calculateProfit(balance, years - 1, profitPercent));
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double initialBalance;
        int years;

        System.out.print("Initial balance amount: ");
        initialBalance = sc.nextInt();
        System.out.print("Investment duration (years): ");
        years = sc.nextInt();

        System.out.print("Balance after " + years + " years: ");
        System.out.println(calculateProfit(initialBalance, years));

        // Question 3
        System.out.println("\ncalculateProfit(100000, 0) = " + calculateProfit(100000, 0));
        System.out.println("calculateProfit(100000, 1) = " + calculateProfit(100000, 1));

        // Question 4
        System.out.printf("%nProfit 5%%, 3 years : Rp%,.2f%n", calculateProfit(100000, 3, 5));
        System.out.printf("Profit 10%%, 3 years: Rp%,.2f%n", calculateProfit(100000, 3, 10));
        sc.close();
    }
}
```

<font color=557945><b>Output:</b></font>

```
Initial balance amount: 100000
Investment duration (years): 3
Balance after 3 years: 136763.10000000003

calculateProfit(100000, 0) = 100000.0
calculateProfit(100000, 1) = 111000.00000000001

Profit 5%, 3 years : Rp115,762.50
Profit 10%, 3 years: Rp133,100.00
```

<font color=E11A45><b>Question:</b></font>
1. In Experiment3, point out the Base Case and the Recursion Call in the `calculateProfit()` function, and explain the purpose of each.
2. Write out the trace of the expansion phase and the substitution phase for the call `calculateProfit(100000,3)`, then run the program to check the result.
3. Predict the results of the calls `calculateProfit(100000,0)` and `calculateProfit(100000,1)`, then verify them by running the program.
4. Modify the `calculateProfit()` function so that the profit percentage becomes an additional parameter. Test the program with an initial balance of Rp100,000, profit percentages of 5% and 10%, and an investment duration of 3 years. Compare the results.

<font color=FF9C4C><b>Answer:</b></font>

1. - **Base Case:**
```java
if (years == 0) {
    return (balance);
}
```
When there are 0 years left, no more profit is added, so the function just gives back the balance. This stops the recursion.
- **Recursion Call:**
```java
return (1.11 * calculateProfit(balance, years - 1));
```
The balance this year = 1.11 × the balance of the year before. The function calls itself with one year less, until the years become 0.

2. Trace of `calculateProfit(100000, 3)`:

**Expansion phase:**
```
calculateProfit(100000, 3) = 1.11 * calculateProfit(100000, 2)
calculateProfit(100000, 2) = 1.11 * calculateProfit(100000, 1)
calculateProfit(100000, 1) = 1.11 * calculateProfit(100000, 0)
calculateProfit(100000, 0) = 100000          <- Base Case (years = 0)
```
**Substitution phase:**
```
calculateProfit(100000, 1) = 1.11 * 100000 = 111000
calculateProfit(100000, 2) = 1.11 * 111000 = 123210
calculateProfit(100000, 3) = 1.11 * 123210 = 136763.1
```
The program prints `136763.10000000003`, which is the same as 136,763.1 ✔. The tiny `...00003` at the end appears because a computer can't store numbers like 1.11 perfectly in a `double`, so there is a very small rounding error. We can hide it with `printf("%.2f", ...)`.

3. My prediction:
- `calculateProfit(100000, 0)` = **100000**, because 0 years means no profit (the Base Case runs right away).
- `calculateProfit(100000, 1)` = **111000**, because 1 year adds 11% (1.11 × 100000).

The program shows `100000.0` and `111000.00000000001`, so both are correct ✔ (the last one has the same tiny rounding error as in Question 2).

4. The new function with the profit percentage as a parameter (in the code above):
```java
static double calculateProfit(double balance, int years, double profitPercent) {
    if (years == 0) {
        return (balance);
    } else {
        return ((1 + profitPercent / 100) * calculateProfit(balance, years - 1, profitPercent));
    }
}
```
`1 + profitPercent / 100` turns 5% into 1.05 and 10% into 1.10. I wrote it as a second function with the same name but 3 parameters (overloading), so the old function still works.

Results for Rp100,000 over 3 years:

| Profit | Calculation | Balance after 3 years |
|---|---|---|
| 5% | 100,000 × 1.05 × 1.05 × 1.05 | Rp115,762.50 |
| 10% | 100,000 × 1.10 × 1.10 × 1.10 | Rp133,100.00 |

With 10%, the balance grows by Rp33,100, more than **twice** the 5% growth (Rp15,762.50). This is because the profit is added to the balance every year, and the next year's profit is calculated from the bigger balance (this is called compound profit).

***
## ASSIGNMENT

### Assignment 1: Sum of the First N Even Numbers (attendance number 08 → even)

<font color=8E44AD><b>Task:</b></font>
Create a program with a recursive function and an iterative function to calculate and print the total of the first N even numbers (2 + 4 + 6 + 8 + …). Compare the results of the two functions.

<font color=D9361E><b>Code:</b></font>

```java
package week16.assignment;

import java.util.Scanner;

public class SumEven08 {
    // Recursive: sum of the first n even numbers
    static int sumEvenRecursive(int n) {
        if (n == 0) {
            return 0;
        } else {
            return 2 * n + sumEvenRecursive(n - 1);
        }
    }

    // Recursive: prints "2 + 4 + ... + 2n"
    static String seriesRecursive(int n) {
        if (n == 1) {
            return "2";
        } else {
            return seriesRecursive(n - 1) + " + " + (2 * n);
        }
    }

    // Iterative: sum of the first n even numbers
    static int sumEvenIterative(int n) {
        int total = 0;
        for (int i = 1; i <= n; i++) {
            total += 2 * i;
        }
        return total;
    }

    // Iterative: prints "2 + 4 + ... + 2n"
    static String seriesIterative(int n) {
        String series = "";
        for (int i = 1; i <= n; i++) {
            series += (2 * i);
            if (i < n) {
                series += " + ";
            }
        }
        return series;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter N: ");
        int n = sc.nextInt();

        int recursive = sumEvenRecursive(n);
        int iterative = sumEvenIterative(n);

        System.out.println("\nRecursive:");
        System.out.println(seriesRecursive(n) + " = " + recursive);
        System.out.println("\nIterative:");
        System.out.println(seriesIterative(n) + " = " + iterative);

        System.out.println();
        if (recursive == iterative) {
            System.out.println("Both functions give the same result.");
        } else {
            System.out.println("The results are different!");
        }
        sc.close();
    }
}
```

<font color=557945><b>Output:</b></font>

```
Enter N: 5

Recursive:
2 + 4 + 6 + 8 + 10 = 30

Iterative:
2 + 4 + 6 + 8 + 10 = 30

Both functions give the same result.
```

The n-th even number is `2 * n`. The recursive function adds `2 * n` to the sum of the first `n - 1` even numbers, and stops when `n` is 0. The iterative function adds `2 * i` in a loop. Both give 30 for N = 5 (2 + 4 + 6 + 8 + 10 = 30 ✔).

### Assignment 2: Tiered Discount

<font color=8E44AD><b>Task:</b></font>
A store gives a tiered discount of 10% at each stage, applied to the price after the previous discount. Create a program with a recursive function to calculate the final price, using the initial price and the number of discount stages as input. Display the price at each stage and the final price.

<font color=D9361E><b>Code:</b></font>

```java
package week16.assignment;

import java.util.Scanner;

public class TieredDiscount08 {
    // Applies 10% discount per stage and prints the price after each stage
    static double finalPrice(double price, int currentStage, int totalStages) {
        if (currentStage > totalStages) {       // Base Case: no more stages
            return price;
        } else {                                // Recursion Call
            double newPrice = price * 0.9;
            System.out.printf("Price after discount stage %d: Rp%.2f%n", currentStage, newPrice);
            return finalPrice(newPrice, currentStage + 1, totalStages);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the initial price: ");
        double price = sc.nextDouble();
        System.out.print("Enter the number of discount stages: ");
        int stages = sc.nextInt();

        System.out.println();
        double result = finalPrice(price, 1, stages);
        System.out.printf("%nFinal price: Rp%.2f%n", result);
        sc.close();
    }
}
```

<font color=557945><b>Output:</b></font>

```
Enter the initial price: 100000
Enter the number of discount stages: 3

Price after discount stage 1: Rp90000.00
Price after discount stage 2: Rp81000.00
Price after discount stage 3: Rp72900.00

Final price: Rp72900.00
```

Each call takes 10% off the current price (`price * 0.9`), prints it, and calls itself for the next stage. When `currentStage` is bigger than the number of stages, the Base Case returns the final price. Check: 100,000 × 0.9 × 0.9 × 0.9 = 72,900 ✔.
