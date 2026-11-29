***
> Name : Dewi Novita Sari
> 
> NIM	: 264107020002
> 
> Class : TI-1I
* * *
<h2 style="text-align: center"> JOBSHEET 11 
2-Dimensional Arrays  </h2>

***
<br>

## Experiment 1: Declaration, Initialization, and Displaying a 2-Dimensional Array 

<font color=E11A45><b>Question:</b></font>
1. Must the elements of an array be filled in order, starting from index 0? Explain! 
2. Temporarily comment out the line `audience[3][1] = "Hana";`, then compile and run again. 
What is printed for row 4 now? Explain using the default values of arrays. 
3. Restore the line you commented out in Question 2. Why is it important to fill every element 
before the array is displayed? 
4. Add the following code after Step 4. Explain the purpose of `audience.length` and 
`audience[0].length`! 
```
1   System.out.println(audience.length);
2   System.out.println(audience[0].length);
3   System.out.println(audience[1].length);
4   System.out.println(audience[2].length);
5   System.out.println(audience[3].length); 
```
Code 6: length of the array and length of each row 

5. Do `audience[0].length, audience[1].length, audience[2].length,` and `audience[3].length` 
have the same value? Why? 
6. Modify the code in Question 4 to display the length of every row using a for loop. Compile, 
run, and observe the result. 
```
1   System.out.println(audience.length);
2
3   for (int i = 0; i < audience.length; i++) {
4     System.out.println("Length of row " + (i + 1) + ": " + 
    audience[i].length);
5   } 
```
Code 7: length of every row with a for loop 

7. Modify the code in Question 5 to display the length of every row using a foreach loop. 
Compile, run, and observe the result. 
```
1   System.out.println(audience.length);
2
3   for (String[] rowAudience : audience) {
4      System.out.println("Row length: " + rowAudience.length);
5 } 
```
Code 8: length of every row with a foreach loop 

8. Add code to display the names in row 3 (index 2) using a `for` loop. Compile, run, and 
observe the result. 
```
1 System.out.println("Audience in row 3: ");
2
3 for (int i = 0; i < audience[2].length; i++) {
4     System.out.println(audience[2][i]);
5 } 
```
Code 9: audience in row 3 with a for loop

9. Modify the code in Question 8 to use a foreach loop. Compile, run, and observe the result. 
```
1 System.out.println("Audience in row 3: ");
2
3 for (String name : audience[2]) {
4     System.out.println(name);
5 } 
```
Code 10: audience in row 3 with a foreach loop 

10. Modify the code in Question 9 to display the audience of every row. Use String.join(), 
compile, run, and observe the result. 
```
1   for (int i = 0; i < audience.length; i++) {
2       System.out.println("Audience in row " + (i + 1) + ": " + String.join(", ", audience[i]));
3 } 
```
Code 11: audience of every row with String.join() 
12. In your opinion, what are the advantages and disadvantages of a foreach loop compared to 
a for loop? 
13. What is the maximum row index of the array audience? Where does this value come from? 
14. What is the maximum column index of the array audience? Is it the same for every row? 
15. What does String.join() do? Explain the parameters it receives. 
 
 >Discussion Questions: In Step 2, every row was created with `new String[4][2].` If you write 
`audience[1] = null;` and then call `audience[1].length`, what happens? Compare it with 
`audience[1][0] = null;`. Explain the difference between a row that is null and an element that 
is null. 
Can `audience.length` change after the array has been created? What if you want to add a row? 
Discuss the limitations of arrays in Java. 

<font color=FF9C4C><b>Answer:</b></font>

1. No, it doesn't have to be in order. We can fill the elements in any order we want, for example `audience[3][1]` first and then `audience[0][0]`. The index only tells Java **where** to put the value, like a seat number in a cinema. People don't have to sit in order from the first seat. The only rule is that the index must exist (row 0–3 and column 0–1).

2. Output after `audience[3][1] = "Hana";` is commented out:
```
Amin 	 Bena
Candra 	 Dela
Eka 	 Farhan
Gisel 	 null
```
Row 4 prints `Gisel` and `null`. When we create an array with `new String[4][2]`, Java fills every element with a **default value** first. For `String` (and other objects), the default value is `null`, which means "empty, no data". Because we never put a name in `audience[3][1]`, it still has its default value, so `null` is printed.

3. It is important because an element that is not filled is still `null`.
- The output looks wrong or confusing for the user (they see the word `null`).
- If we use that element, for example `audience[3][1].length()` to count the letters of the name, the program will crash with a `NullPointerException`, because there is no name to count.

So we should fill every element first, or check it with `if (... != null)` before using it.

4. Output:
```
4
2
2
2
2
```
- `audience.length` is the **number of rows** in the array. The array has 4 rows, so it prints 4.
- `audience[0].length` is the **number of columns in row 0** (the first row). Row 0 has 2 elements, so it prints 2. The same goes for `audience[1].length`, `audience[2].length`, and `audience[3].length`.

5. Yes, all of them are 2. This is because the array was created with `new String[4][2]`, which means 4 rows and **every row** gets 2 columns. So all rows have the same length.

6. Code:
```
System.out.println(audience.length);

for (int i = 0; i < audience.length; i++) {
    System.out.println("Length of row " + (i + 1) + ": " + audience[i].length);
}
```
Output:
```
4
Length of row 1: 2
Length of row 2: 2
Length of row 3: 2
Length of row 4: 2
```
The loop goes from row 0 to row 3. In every round, `audience[i].length` shows how many columns the row has. `(i + 1)` is used so the row number starts from 1, not 0. The result is the same as Question 4, but the code is shorter and still works if the number of rows changes.

7. Code:
```
System.out.println(audience.length);

for (String[] rowAudience : audience) {
    System.out.println("Row length: " + rowAudience.length);
}
```
Output:
```
4
Row length: 2
Row length: 2
Row length: 2
Row length: 2
```
In a foreach loop, `rowAudience` takes **one whole row** at a time. Each row is a 1-dimensional array, so its type is `String[]`. Then `rowAudience.length` gives the length of that row. Because there is no index, we can't show "row 1, row 2, ..." without adding our own counter.

8. Code:
```
System.out.println("Audience in row 3: ");

for (int i = 0; i < audience[2].length; i++) {
    System.out.println(audience[2][i]);
}
```
Output:
```
Audience in row 3: 
Eka
Farhan
```
Row 3 has index 2. The row number stays at `[2]`, and only the column `i` changes (0 and 1), so the loop prints every name in that row.

9. Code:
```
System.out.println("Audience in row 3: ");

for (String name : audience[2]) {
    System.out.println(name);
}
```
Output:
```
Audience in row 3: 
Eka
Farhan
```
The output is the same as Question 8. Here the foreach takes the names in `audience[2]` one by one and puts each one into the variable `name`, so we don't need to write `audience[2][i]`.

10. Code:
```
for (int i = 0; i < audience.length; i++) {
    System.out.println("Audience in row " + (i + 1) + ": " + String.join(", ", audience[i]));
}
```
Output:
```
Audience in row 1: Amin, Bena
Audience in row 2: Candra, Dela
Audience in row 3: Eka, Farhan
Audience in row 4: Gisel, Hana
```
The loop visits every row. `String.join(", ", audience[i])` joins all the names in that row into one line, separated by a comma and a space. So we don't need a second (inner) loop to print the names.

12. Foreach loop compared to for loop:
- **Advantages of foreach:** the code is shorter and easier to read, we don't need to write the index or the stopping condition, and we can't make a mistake like going past the last index (`ArrayIndexOutOfBoundsException`).
- **Disadvantages of foreach:** there is no index, so we don't know the position (for example "row 2"), we can't change the value inside the array, we can't jump or skip in a custom way (for example only even indexes or going backwards), and it always starts from the first element to the last.

So foreach is good for **reading/displaying** all data, while for is better when we need the **index** or want to **change** the data.

13. The maximum row index is **3**. It comes from `audience.length - 1` = 4 - 1 = 3. The array has 4 rows, but the index starts from 0, so the rows are 0, 1, 2, and 3.

14. The maximum column index is **1**. It comes from `audience[i].length - 1` = 2 - 1 = 1. In this array it is the same for every row, because all rows were created with 2 columns (`new String[4][2]`). But in other arrays where each row has a different length (like in Experiment 3), the maximum column index can be different for each row.

15. `String.join()` joins many Strings into **one String**, with a separator between them. It receives 2 parameters:
- **First parameter (delimiter):** the text that is put between each element, for example `", "`.
- **Second parameter (elements):** the data to join, for example an array of String like `audience[i]`, or several Strings written one by one.

Example: `String.join(", ", audience[0])` gives `"Amin, Bena"`.

**Discussion:**
- **Row that is null:** if we write `audience[1] = null;` the whole row 2 is removed, so there is no array there anymore. Then `audience[1].length` crashes:
```
Exception in thread "main" java.lang.NullPointerException: Cannot read the array length because "audience[1]" is null
```
- **Element that is null:** if we write `audience[1][0] = null;` only one seat becomes empty. Row 2 still exists, so `audience[1].length` still prints 2, and `audience[1][0]` just prints `null` without an error.
- **The difference:** a null row is like the whole row of seats is gone, so we can't ask how many seats it has. A null element is like one seat that is empty, but the row of seats is still there.
- **Can `audience.length` change?** No. After the array is created, its size is fixed, so `audience.length` stays 4. If we want to add a row, we must make a **new, bigger array** (for example `new String[5][2]`), copy the old data into it, and then fill the new row.
- **Limitations of arrays in Java:** the size is fixed and can't grow or shrink, all elements must have the same data type, adding or removing data means copying to a new array, and using a wrong index makes the program crash. For data that keeps changing in size, Java has `ArrayList`.

***
## Experiment 2: Scanner and Loops for Input and Output of a 2-Dimensional Array
<font color=E11A45><b>Question:</b></font>
1. Must the elements of an array be filled from Scanner in order, starting from index 0? 
Explain! 
2. Modify the program so that it shows the following menu: 
```
Menu     Function
1        Enter audience data 
2        Show the audience list 
3        Exit 
```
 
3. Modify the program to handle a row or column number that does not exist (for example 
row 7 or column 0). 
4. In menu 1, display a warning if the chosen seat is already taken by another audience 
member, then ask for the row and column again. 
 >Hint: A seat is taken when `audience[row - 1][col - 1] != null`. The range must also be 
checked against `audience.length` for rows, and `audience[row - 1].length` for columns. 
 
5. In menu 2, if a seat is empty `(null)`, display `***` instead of `null`. 
 
 >Discussion Questions: If the user types letters at the row prompt, `nextInt()` throws an 
`InputMismatchException.` Try it, then discuss how the program should handle this input error. 
If the user decides the number of rows and columns at run time, which part of the code must 
change? Why can a 2-dimensional array not change its size after it is created? 
<font color=FF9C4C><b>Answer:</b></font>

1. No, it doesn't have to be in order. In this program the user chooses the row and column, so the data can be filled in any order. For example, the first person can sit in row 3 column 2, and the next person in row 1 column 1. The seats that are not filled yet just stay `null`.

2. The menu is printed at the start of the `do-while` loop, so it appears again every time an action is finished:
```
System.out.println("\nMenu     Function");
System.out.println("1        Enter audience data");
System.out.println("2        Show the audience list");
System.out.println("3        Exit");
System.out.print("Choose menu: ");
menu = sc.nextInt();
sc.nextLine();
```
The `switch (menu)` then runs `case 1`, `case 2`, or `case 3` based on the number chosen. The loop stops when the user chooses 3 (`while (menu != 3)`).

3. Before saving the name, the program checks if the row and column exist:
```
if (row < 1 || row > audience.length
        || col < 1 || col > audience[row - 1].length) {
    System.out.println("Seat does not exist! Row must be 1-" + audience.length
            + " and column must be 1-" + audience[0].length + ".");
}
```
- `row < 1 || row > audience.length` means the row is smaller than 1 or bigger than the number of rows (4). Example: row 7.
- `col < 1 || col > audience[row - 1].length` means the column is smaller than 1 or bigger than the number of columns in that row (2). Example: column 0.
- `||` means "or", so if **one** of them is wrong, the warning is shown.

The row is checked first on purpose. If the row is already wrong (like 7), Java stops checking and never reads `audience[6]`, so the program doesn't crash.

4. If the seat already has a name, the program shows a warning and asks for the row and column again. This is done with a `while` loop that only stops after the name is saved:
```
boolean saved = false;
while (!saved) {
    System.out.print("Enter row: ");
    row = sc.nextInt();
    System.out.print("Enter column: ");
    col = sc.nextInt();
    sc.nextLine();

    if (row < 1 || row > audience.length
            || col < 1 || col > audience[row - 1].length) {
        System.out.println("Seat does not exist! ...");
    } else if (audience[row - 1][col - 1] != null) {
        System.out.println("Seat is already taken by " + audience[row - 1][col - 1]
                + ". Please choose another seat.");
    } else {
        audience[row - 1][col - 1] = name;
        System.out.println(name + " is seated in row " + row + ", column " + col + ".");
        saved = true;
    }
}
```
- `saved` starts as `false`, so the loop keeps asking.
- `audience[row - 1][col - 1] != null` means the seat already has a name, so it is taken.
- Only when the seat exists **and** is empty, the name is saved and `saved` becomes `true`, so the loop stops.
- We use `row - 1` and `col - 1` because the user counts from 1, but the array index starts from 0.

5. When showing the list, every seat is checked first:
```
for (int i = 0; i < audience.length; i++) {
    System.out.print("Row " + (i + 1) + ": ");
    for (int j = 0; j < audience[i].length; j++) {
        if (audience[i][j] != null) {
            System.out.print(audience[i][j] + "\t");
        } else {
            System.out.print("***\t");
        }
    }
    System.out.println();
}
```
If the seat has a name, the name is printed. If it is `null` (empty), `***` is printed instead.

Full code after all modifications:
```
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
            System.out.println("\nMenu     Function");
            System.out.println("1        Enter audience data");
            System.out.println("2        Show the audience list");
            System.out.println("3        Exit");
            System.out.print("Choose menu: ");
            menu = sc.nextInt();
            sc.nextLine();

            switch (menu) {
                case 1:
                    System.out.print("Enter name: ");
                    name = sc.nextLine();

                    boolean saved = false;
                    while (!saved) {
                        System.out.print("Enter row: ");
                        row = sc.nextInt();
                        System.out.print("Enter column: ");
                        col = sc.nextInt();
                        sc.nextLine();

                        if (row < 1 || row > audience.length
                                || col < 1 || col > audience[row - 1].length) {
                            System.out.println("Seat does not exist! Row must be 1-" + audience.length
                                    + " and column must be 1-" + audience[0].length + ".");
                        } else if (audience[row - 1][col - 1] != null) {
                            System.out.println("Seat is already taken by " + audience[row - 1][col - 1]
                                    + ". Please choose another seat.");
                        } else {
                            audience[row - 1][col - 1] = name;
                            System.out.println(name + " is seated in row " + row + ", column " + col + ".");
                            saved = true;
                        }
                    }
                    break;

                case 2:
                    System.out.println("Audience list:");
                    for (int i = 0; i < audience.length; i++) {
                        System.out.print("Row " + (i + 1) + ": ");
                        for (int j = 0; j < audience[i].length; j++) {
                            if (audience[i][j] != null) {
                                System.out.print(audience[i][j] + "\t");
                            } else {
                                System.out.print("***\t");
                            }
                        }
                        System.out.println();
                    }
                    break;

                case 3:
                    System.out.println("Bye..");
                    break;

                default:
                    System.out.println("Menu not valid");
            }
        } while (menu != 3);

        sc.close();
    }
}
```
Output:
```
Menu     Function
1        Enter audience data
2        Show the audience list
3        Exit
Choose menu: 1
Enter name: Amin
Enter row: 1
Enter column: 1
Amin is seated in row 1, column 1.

Menu     Function
1        Enter audience data
2        Show the audience list
3        Exit
Choose menu: 1
Enter name: Bena
Enter row: 7
Enter column: 1
Seat does not exist! Row must be 1-4 and column must be 1-2.
Enter row: 1
Enter column: 0
Seat does not exist! Row must be 1-4 and column must be 1-2.
Enter row: 1
Enter column: 1
Seat is already taken by Amin. Please choose another seat.
Enter row: 1
Enter column: 2
Bena is seated in row 1, column 2.

Menu     Function
1        Enter audience data
2        Show the audience list
3        Exit
Choose menu: 2
Audience list:
Row 1: Amin	Bena	
Row 2: ***	***	
Row 3: ***	***	
Row 4: ***	***	

Menu     Function
1        Enter audience data
2        Show the audience list
3        Exit
Choose menu: 3
Bye..
```

**Discussion:**
- **Typing letters:** if the user types letters (for example `abc`) when asked for the row, `nextInt()` can't read it as a number, so the program stops with:
```
Exception in thread "main" java.util.InputMismatchException
```
The program should check the input first before reading it. One way is using `hasNextInt()`, which checks whether the next input is a number:
```
System.out.print("Enter row: ");
while (!sc.hasNextInt()) {
    System.out.print("Please enter a number! Enter row: ");
    sc.next(); // throw away the wrong input
}
row = sc.nextInt();
```
Another way is using `try-catch` to catch the error so the program doesn't stop.
- **Rows and columns decided at run time:** the part that must change is the array creation. Instead of `new String[4][2]`, we ask the user first and then create the array:
```
System.out.print("Number of rows: ");
int numRows = sc.nextInt();
System.out.print("Number of columns: ");
int numCols = sc.nextInt();
String[][] audience = new String[numRows][numCols];
```
The other parts (checking and showing data) don't need to change, because they already use `audience.length` and `audience[i].length` instead of fixed numbers.
- **Why the size can't change:** when an array is created with `new`, Java reserves a fixed block of memory with exactly that number of places. There is no extra space next to it, so the array can't grow or shrink. To get a different size, we must create a new array and copy the data.

***
## Experiment 3: 2-Dimensional Array with Rows of Different Lengths
<font color=E11A45><b>Question:</b></font>
1. What does `Arrays.toString()` do? 
2. In Code 16, `Arrays.toString()` is called on `myNumbers[i]`. Change the call to 
`Arrays.toString(myNumbers)`, then compile and run the program. What is displayed? 
Explain. 
3. Also run `System.out.println(Arrays.deepToString(myNumbers));`. Compare the result with 
Code 16. Why is `deepToString()` needed for a 2-dimensional array? 
4. What is the default value of an array element of type int? 
5. Add the following code to display the length of each row. Compile and run it, then observe 
the result. 
```
1  for (int i = 0; i < myNumbers.length; i++) {
2      System.out.println("Length of row " + (i + 1) + ": " + myNumbers[i].length);
3 } 
```
Code 17: length of each row 

7. The array `myNumbers` has a different length for each row. Can the length of an array be 
changed after it has been instantiated? Explain. 
8. After instantiation, run `myNumbers[0] = new int[7];`, then print `myNumbers.length` and 
`myNumbers[0].length.` Which value changes? Why? 
 
 >Discussion Questions: Run the following code: int[][] copy = myNumbers; copy[0][0] = 99; 
System.out.println(myNumbers[0][0]);. Why does the value in myNumbers change too? What is 
the difference from copying the values one by one with a loop? 
If you want to copy a 2-dimensional array correctly, what would the copying code look like? Is 
clone() enough? Test it with an array that contains arrays. 

<font color=FF9C4C><b>Answer:</b></font>

1. `Arrays.toString()` turns a **1-dimensional array** into one line of text, so we can print all its elements easily without a loop. For example, an int array with 3 elements becomes `[0, 0, 0]`. To use it, we must write `import java.util.Arrays;` at the top.

2. Code:
```
System.out.println(Arrays.toString(myNumbers));
```
Output:
```
[[I@659e0bfd, [I@2a139a55, [I@15db9742]
```
The numbers are not shown. `myNumbers` is a 2-dimensional array, so each element inside it is **another array** (one row). `Arrays.toString()` only looks one level deep, so it doesn't open each row. It only prints a "label" for each row: `[I` means "array of int", and the part after `@` is a code (hash code) that Java uses to identify that array. That code can be different every time the program runs.

3. Code:
```
System.out.println(Arrays.deepToString(myNumbers));
```
Output:
```
[[0, 0, 0, 0, 0], [0, 0, 0], [0]]
```
Code 16 prints each row on its own line, using a loop and `Arrays.toString(myNumbers[i])`. `deepToString()` prints the whole array in one line, without a loop. `deepToString()` is needed for a 2-dimensional array because it goes **deeper**: it opens every row and shows the numbers inside, while `toString()` only shows the labels of the rows.

4. The default value of an `int` array element is **0**. That's why all elements of `myNumbers` are 0, because we never filled them.

5. Code:
```
for (int i = 0; i < myNumbers.length; i++) {
    System.out.println("Length of row " + (i + 1) + ": " + myNumbers[i].length);
}
```
Output:
```
Length of row 1: 5
Length of row 2: 3
Length of row 3: 1
```
Each row has a different length, because each row was created separately: `new int[5]`, `new int[3]`, and `new int[1]`.

7. No, the length of an array can't be changed after it is created. Once `myNumbers[0] = new int[5]` is made, that array will always have 5 elements. We can't add or remove places in it. What we **can** do is replace the whole row with a new array of a different size (like in Question 8), but that is making a new array, not stretching the old one.

8. Code:
```
myNumbers[0] = new int[7];
System.out.println(myNumbers.length);
System.out.println(myNumbers[0].length);
```
Output:
```
3
7
```
- `myNumbers.length` **does not change**, it stays 3, because the number of rows is still 3.
- `myNumbers[0].length` **changes** from 5 to 7. This is because row 0 now points to a brand-new array with 7 elements (all 0). The old array with 5 elements is not used anymore. So the old row didn't grow; it was replaced.

**Discussion:**
- Output of the code:
```
99
```
`int[][] copy = myNumbers;` does **not** copy the numbers. It only copies the "address" of the array. So `copy` and `myNumbers` are two names for the **same array**, like two remote controls for one TV. When we change `copy[0][0]` to 99, `myNumbers[0][0]` also becomes 99.
- **Copying with a loop is different:** with a loop we make a new array and copy the values one by one into it. Then there are two separate arrays, so changing one doesn't change the other.
- **Correct way to copy a 2-dimensional array** (deep copy): make a new outer array, then make a new array for every row and copy each value:
```
int[][] deepCopy = new int[myNumbers.length][];
for (int i = 0; i < myNumbers.length; i++) {
    deepCopy[i] = new int[myNumbers[i].length];
    for (int j = 0; j < myNumbers[i].length; j++) {
        deepCopy[i][j] = myNumbers[i][j];
    }
}
```
After this, `deepCopy[2][0] = 55;` doesn't change `myNumbers[2][0]` (it still prints 0).
- **Is `clone()` enough?** No. `clone()` only copies the **outer** array (the list of rows). The rows inside are still the same arrays as the original. Test:
```
int[][] cloned = myNumbers.clone();
cloned[1][0] = 77;
System.out.println(myNumbers[1][0]);
```
Output:
```
77
```
The original also changed, because row 1 is still shared. So for an array that contains arrays, `clone()` is a shallow copy, and we need the loop above (or call `clone()` on every row) to make a real copy.

***
## Experiment 4: SIAKAD Case Study 
<font color=E11A45><b>Question:</b></font>
1. What if the number of students and the number of courses change? Modify the SIAKAD 
program so that both numbers can be decided while the program runs. 
 >Hint: use Scanner to read the two values, then create the array with `new 
int[numStudents][numCourses]`. Make sure every loop uses length, not a fixed number. 
 
 >Discussion Questions: In Code 20, the variable `totalPerStudent` is declared inside the outer loop. 
What happens if you move the declaration outside the loop? Explain with an example of scores. 
If some scores have not been entered yet (they hold the default value 0), how does this affect the 
average? Discuss whether the program should distinguish "not entered" from "a score of 0".

<font color=FF9C4C><b>Answer:</b></font>

1. The program now asks for the number of students and courses first, and then creates the array with those numbers:
```
package week13.experiment4;

import java.util.Scanner;

public class SIAKAD08 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number of students: ");
        int numStudents = sc.nextInt();
        System.out.print("Enter the number of courses : ");
        int numCourses = sc.nextInt();

        int[][] scores = new int[numStudents][numCourses];

        for (int i = 0; i < scores.length; i++) {
            System.out.println("Enter scores for student no. " + (i + 1));
            double totalPerStudent = 0;

            for (int j = 0; j < scores[i].length; j++) {
                System.out.print("Score for course " + (j + 1) + ": ");
                scores[i][j] = sc.nextInt();
                totalPerStudent += scores[i][j];
            }

            System.out.println("Average score: " + totalPerStudent / scores[i].length);
        }

        System.out.println("\n========================================");
        System.out.println("Average score of each course:");
        for (int j = 0; j < scores[0].length; j++) {
            double totalPerCourse = 0;

            for (int i = 0; i < scores.length; i++) {
                totalPerCourse += scores[i][j];
            }
            System.out.println("Course " + (j + 1) + ": " + totalPerCourse / scores.length);
        }

        sc.close();
    }
}
```
Output:
```
Enter the number of students: 2
Enter the number of courses : 3
Enter scores for student no. 1
Score for course 1: 80
Score for course 2: 90
Score for course 3: 70
Average score: 80.0
Enter scores for student no. 2
Score for course 1: 60
Score for course 2: 70
Score for course 3: 80
Average score: 70.0

========================================
Average score of each course:
Course 1: 70.0
Course 2: 80.0
Course 3: 75.0
```
What changed:
- Two new inputs, `numStudents` and `numCourses`, are read with Scanner before the array is made.
- The array is created with `new int[numStudents][numCourses]`, so its size follows the user's input instead of always being 4 × 3.
- All loops use `scores.length` (number of students) and `scores[i].length` or `scores[0].length` (number of courses), not fixed numbers like 4 or 3. So the loops always match the size of the array, whatever the user types.

**Discussion:**
- **Moving `totalPerStudent` outside the loop:** if it is declared once before the outer loop, it is only set to 0 one time. It is not reset for the next student, so the total of the previous student is carried over.
```
double totalPerStudent = 0;   // outside the loop
for (int i = 0; i < scores.length; i++) {
    for (int j = 0; j < scores[i].length; j++) {
        totalPerStudent += scores[i][j];
    }
    System.out.println("Average score: " + totalPerStudent / scores[i].length);
}
```
Example: student 1 has scores 80, 90, 70 and student 2 has 60, 70, 80. Output:
```
Average score: 80.0
Average score: 150.0
```
Student 1 is correct: (80 + 90 + 70) / 3 = 80. But for student 2, the total starts from 240 (student 1's total), so it becomes 240 + 210 = 450, and 450 / 3 = 150. This is wrong, because the right average is 70. That's why `totalPerStudent` must be declared **inside** the outer loop, so it goes back to 0 for every new student.
- **Scores not entered yet:** an `int` array starts with 0 in every element. If a score is not entered, it still counts as 0 and makes the average lower. Example: a student has 90 and 80, but the third score is not entered yet. The program calculates (90 + 80 + 0) / 3 = 56.67, while the real average of the entered scores is (90 + 80) / 2 = 85.
- **Should the program tell "not entered" apart from "a score of 0"?** Yes. A score of 0 can be a real score (for example the student didn't do the exam), but "not entered" means there is no data yet. If both look the same, the average can be wrong and unfair. One simple way is to use a special value that can't be a real score, like `-1`, for "not entered". Then the program only counts the scores that are not -1:
```
double total = 0;
int count = 0;
for (int j = 0; j < scores[i].length; j++) {
    if (scores[i][j] != -1) {
        total += scores[i][j];
        count++;
    }
}
if (count > 0) {
    System.out.println("Average score: " + total / count);
} else {
    System.out.println("No scores entered yet");
}
```
To use this, every element must be filled with -1 first when the array is created.

***
## ASSIGNMENT
<font color=D9361E><b>Code:</b></font>

```
package week13.assignment;

import java.util.Scanner;

public class Survey08 {
    public static void main(String[] args) {
        int numRespondents = 10;
        int numQuestions = 6;

        String[] questions = {
            "The app is easy to use",
            "Products arrive on time",
            "Product quality matches the description",
            "Payment process is simple",
            "Customer service responds quickly",
            "Overall, I am satisfied with this store"
        };

        Scanner sc = new Scanner(System.in);
        int[][] survey = new int[numRespondents][numQuestions];

        System.out.println("=== Customer Satisfaction Survey ===");
        System.out.println("Scale: 1 = strongly disagree, 5 = strongly agree\n");

        // 1. Store the survey results
        for (int i = 0; i < numRespondents; i++) {
            System.out.println("Respondent " + (i + 1));
            for (int j = 0; j < numQuestions; j++) {
                int answer;
                do {
                    System.out.print("  Q" + (j + 1) + ". " + questions[j] + " (1-5): ");
                    answer = sc.nextInt();
                    if (answer < 1 || answer > 5) {
                        System.out.println("  Invalid answer! Please enter a number from 1 to 5.");
                    }
                } while (answer < 1 || answer > 5);
                survey[i][j] = answer;
            }
        }

        // 2. Average score for each respondent (per row)
        System.out.println("\n=== Average per Respondent ===");
        for (int i = 0; i < numRespondents; i++) {
            int total = 0;
            for (int j = 0; j < numQuestions; j++) {
                total += survey[i][j];
            }
            double average = (double) total / numQuestions;
            System.out.printf("Respondent %d: %.2f%n", i + 1, average);
        }

        // 3. Average score for each question (per column)
        System.out.println("\n=== Average per Question ===");
        for (int j = 0; j < numQuestions; j++) {
            int total = 0;
            for (int i = 0; i < numRespondents; i++) {
                total += survey[i][j];
            }
            double average = (double) total / numRespondents;
            System.out.printf("Q%d. %s : %.2f%n", j + 1, questions[j], average);
        }

        // 4. Overall average score
        int grandTotal = 0;
        for (int i = 0; i < numRespondents; i++) {
            for (int j = 0; j < numQuestions; j++) {
                grandTotal += survey[i][j];
            }
        }
        double overallAverage = (double) grandTotal / (numRespondents * numQuestions);

        System.out.println("\n=== Overall Result ===");
        System.out.printf("Overall customer satisfaction score: %.2f out of 5%n", overallAverage);
        System.out.println("(average of all answers from " + numRespondents
                + " respondents for " + numQuestions + " questions)");

        sc.close();
    }
}
```

<font color=557945><b>Output:</b></font>

```
=== Customer Satisfaction Survey ===
Scale: 1 = strongly disagree, 5 = strongly agree

Respondent 1
  Q1. The app is easy to use (1-5): 4
  Q2. Products arrive on time (1-5): 5
  Q3. Product quality matches the description (1-5): 4
  Q4. Payment process is simple (1-5): 3
  Q5. Customer service responds quickly (1-5): 4
  Q6. Overall, I am satisfied with this store (1-5): 5
Respondent 2
  Q1. The app is easy to use (1-5): 7
  Invalid answer! Please enter a number from 1 to 5.
  Q1. The app is easy to use (1-5): 3
  Q2. Products arrive on time (1-5): 3
  Q3. Product quality matches the description (1-5): 4
  Q4. Payment process is simple (1-5): 3
  Q5. Customer service responds quickly (1-5): 4
  Q6. Overall, I am satisfied with this store (1-5): 4
...
(Respondent 3 to 10 are entered the same way)
...

=== Average per Respondent ===
Respondent 1: 4.17
Respondent 2: 3.50
Respondent 3: 4.67
Respondent 4: 3.00
Respondent 5: 4.17
Respondent 6: 3.00
Respondent 7: 4.50
Respondent 8: 3.67
Respondent 9: 3.50
Respondent 10: 4.83

=== Average per Question ===
Q1. The app is easy to use : 3.80
Q2. Products arrive on time : 4.00
Q3. Product quality matches the description : 3.90
Q4. Payment process is simple : 3.80
Q5. Customer service responds quickly : 3.70
Q6. Overall, I am satisfied with this store : 4.20

=== Overall Result ===
Overall customer satisfaction score: 3.90 out of 5
(average of all answers from 10 respondents for 6 questions)
```
The program accepts 10 × 6 answers (an answer outside 1–5 is asked again), then shows 10 averages for the respondents, 6 averages for the questions, and 1 overall average.