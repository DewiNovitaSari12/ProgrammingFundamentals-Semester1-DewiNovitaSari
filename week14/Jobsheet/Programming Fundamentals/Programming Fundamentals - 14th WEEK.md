***
> Name : Dewi Novita Sari
> 
> NIM	: 264107020002
> 
> Class : TI-1I
* * *
<h2 style="text-align: center"> JOBSHEET 12 
Functions 1 </h2>

***
<br>

## Experiment 1: Creating a Function Without Parameters

```java
package week14.experiment1;

public class Cafe08 {
    public static void Menu() {
        System.out.println("===== CAFE RESTAURANT MENU =====");
        System.out.println("1. Black Coffee - Rp 15,000");
        System.out.println("2. Cappuccino - Rp 20,000");
        System.out.println("3. Latte - Rp 22,000");
        System.out.println("4. Teh Tarik - Rp 12,000");
        System.out.println("5. Toast - Rp 10,000");
        System.out.println("6. Fried Noodles - Rp 18,000");
        System.out.println("================================");
        System.out.println("Please choose the menu you would like.");
    }

    // Question 1: a function without parameters that returns a value
    public static int menuCount() {
        return 6;
    }

    public static void main(String[] args) {
        Menu();
        System.out.println("Number of menu items: " + menuCount());
    }
}
```

<font color=557945><b>Output:</b></font>

```
===== CAFE RESTAURANT MENU =====
1. Black Coffee - Rp 15,000
2. Cappuccino - Rp 20,000
3. Latte - Rp 22,000
4. Teh Tarik - Rp 12,000
5. Toast - Rp 10,000
6. Fried Noodles - Rp 18,000
================================
Please choose the menu you would like.
Number of menu items: 6
```

<font color=E11A45><b>Question:</b></font>
1. Does a function without parameters always have to be of type void? Explain, then give one example of a parameterless function that returns a value in the context of the cafe program (for example, `menuCount()` which returns the value 6).
2. Call the `Menu()` function three times inside the main function, then run the program. Compare it with displaying the menu list three times by writing the statements directly in main without a function: how many lines of code must be written in each approach? What are the benefits of using functions?
3. Remove the `static` keyword from the `Menu()` function, then compile the program. What error message appears? Explain why this error occurs.
4. Move the declaration of the `Menu()` function below the main function, then run the program. Does the result change? Describe the execution flow of the program, from the moment it starts until the menu list appears on the screen, then explain why the order in which functions are written inside a class does not affect their execution order.

<font color=FF9C4C><b>Answer:</b></font>

1. No, it doesn't have to be `void`. "No parameters" only means the function **does not need any input**. It can still **give back** a value with `return`. `void` means "gives nothing back", and that is a different thing.

Example in the cafe program:
```java
public static int menuCount() {
    return 6;
}
```
In main: `System.out.println("Number of menu items: " + menuCount());` prints `Number of menu items: 6`. The function needs no input, but it returns the number 6.

2. Code with a function:
```java
public static void main(String[] args) {
    Menu();
    Menu();
    Menu();
}
```
The menu is printed 3 times, exactly the same each time.
- **With a function:** the `Menu()` function has 10 lines (11 with the closing `}`), and main only needs **3 lines** to call it. Total around **13 lines**.
- **Without a function:** we must copy the 10 `println` lines 3 times, so main has **30 lines**.

Benefits of functions: the code is shorter, we don't repeat ourselves, it is easier to read, and if a price changes we only fix it **in one place** (inside `Menu()`), not in 3 places.

3. Error message:
```
Cafe08.java:3: error: non-static method Menu() cannot be referenced from a static context
    public static void main(String[] args) { Menu(); }
                                             
1 error
```
`main` is `static`, which means it belongs to the **class** and can run without making an object. A function without `static` belongs to an **object**, so it can only be called after we make an object with `new Cafe08()`. Since `main` has no object, Java doesn't know which object's `Menu()` to call, so it shows this error.

4. No, the result does not change. The menu still appears the same way.

Execution flow:
1. We run the program, and Java looks for the `main` function first.
2. `main` runs line by line and meets `Menu();`.
3. The program **jumps** to the `Menu()` function and runs all of its `println` lines, so the menu is printed.
4. When `Menu()` is finished, the program **goes back** to `main` to the line after the call.
5. `main` has no more lines, so the program stops.

The order of writing doesn't matter because Java reads the **whole class first** when compiling, so it already knows every function in it. A program always **starts from main**, and a function only runs **when it is called**, not because of its position in the file. It's like a recipe book: the page number of a recipe doesn't matter, what matters is which recipe you choose to cook.

***
## Experiment 2: Creating a Function With Parameters

<font color=E11A45><b>Question:</b></font>
1. What is the purpose of parameters in a function? Explain by referring to the parameters `customerName` and `isMember` of the `Menu()` function: how do the values passed from main affect the output? Compare the results of `Menu("Andi", true)` and `Menu("Budi", false)` in step 4.
2. Explain the difference between a parameter and an argument by pointing directly at the declaration `Menu(String customerName, boolean isMember)` and the call `Menu("Andi", true)`.
3. Try the following two calls one at a time: `Menu()` and `Menu(true, "Andi")`. Write down the error message that appears for each call. Based on these two errors, what rules must arguments follow when calling a function?
4. Modify the program as follows:
    - a. Add a parameter `visitHour` (int) to the `Menu()` function. If `visitHour` is between 14 and 16, display the message "Happy Hour! 20% discount on all drinks".
    - b. Change the main function so that the customer name, member status (y/n), and visit hour are read from the keyboard using Scanner, then passed as arguments to `Menu()`.
    - c. Test the program for a customer named "Budi" who is a member and arrives at 15:00.
5. Look at the following code snippet. Write down the output it produces, then explain why changing the value of name inside the `changeName()` function does not affect the variable name in the main function. Based on this result, is a parameter the same as a variable in main? Explain.
```java
public static void changeName(String name) {
    name = "Guest";
    System.out.println("Inside the function: " + name);
}

public static void main(String[] args) {
    String name = "Andi";
    changeName(name);
    System.out.println("In main: " + name);
}
```

<font color=FF9C4C><b>Answer:</b></font>

1. Parameters are like **empty boxes** that the function uses to receive data from outside. With parameters, one function can give **different results** depending on the data we send.
- `customerName` decides the name in the welcome message.
- `isMember` decides if the member discount message is shown or not.

Output of `Menu("Andi", true)`:
```
Welcome, Andi!
You are a member, enjoy 10% off every purchase!
===== CAFE RESTAURANT MENU =====
...
```
Output of `Menu("Budi", false)`:
```
Welcome, Budi!
===== CAFE RESTAURANT MENU =====
...
```
For Andi, the name is "Andi" and the member message appears because `isMember` is `true`. For Budi, the name changes to "Budi" and the member message **does not appear** because `isMember` is `false`. The menu list stays the same.

2. - **Parameter** = the variable written in the **declaration** of the function: `customerName` and `isMember` in `Menu(String customerName, boolean isMember)`. It is the "empty box" with a name and a type.
- **Argument** = the **real value** we send when we **call** the function: `"Andi"` and `true` in `Menu("Andi", true)`.

So when the function is called, `customerName` gets `"Andi"` and `isMember` gets `true`.

3. Calling `Menu()`:
```
Cafe08.java:3: error: method Menu in class Cafe08 cannot be applied to given types;
    public static void main(String[] args) { Menu(); }
                                             ^
  required: String,boolean
  found:    no arguments
  reason: actual and formal argument lists differ in length
1 error
```
Calling `Menu(true, "Andi")`:
```
Cafe08.java:3: error: incompatible types: boolean cannot be converted to String
    public static void main(String[] args) { Menu(true, "Andi"); }
                                                  ^
1 error
```
Rules for arguments:
- The **number** of arguments must be the same as the number of parameters (here 2).
- The **data type** of each argument must match its parameter.
- The **order** must be the same as the declaration (first a `String`, then a `boolean`).

4. Code:
```java
package week14.experiment2;

import java.util.Scanner;

public class Cafe08 {
    public static void Menu(String customerName, boolean isMember, int visitHour) {
        System.out.println("Welcome, " + customerName + "!");

        if (isMember) {
            System.out.println("You are a member, enjoy 10% off every purchase!");
        }

        if (visitHour >= 14 && visitHour <= 16) {
            System.out.println("Happy Hour! 20% discount on all drinks");
        }

        System.out.println("===== CAFE RESTAURANT MENU =====");
        System.out.println("1. Black Coffee - Rp 15,000");
        System.out.println("2. Cappuccino - Rp 20,000");
        System.out.println("3. Latte - Rp 22,000");
        System.out.println("4. Teh Tarik - Rp 12,000");
        System.out.println("5. Toast - Rp 10,000");
        System.out.println("6. Fried Noodles - Rp 18,000");
        System.out.println("================================");
        System.out.println("Please choose the menu you would like.");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Customer name: ");
        String customerName = sc.nextLine();
        System.out.print("Member (y/n): ");
        boolean isMember = sc.nextLine().equalsIgnoreCase("y");
        System.out.print("Visit hour (0-23): ");
        int visitHour = sc.nextInt();

        System.out.println();
        Menu(customerName, isMember, visitHour);
        sc.close();
    }
}
```

Output (Budi, member, arrives at 15:00):
```
Customer name: Budi
Member (y/n): y
Visit hour (0-23): 15

Welcome, Budi!
You are a member, enjoy 10% off every purchase!
Happy Hour! 20% discount on all drinks
===== CAFE RESTAURANT MENU =====
1. Black Coffee - Rp 15,000
2. Cappuccino - Rp 20,000
3. Latte - Rp 22,000
4. Teh Tarik - Rp 12,000
5. Toast - Rp 10,000
6. Fried Noodles - Rp 18,000
================================
Please choose the menu you would like.
```

Because Budi is a member, the member message appears, and because 15 is between 14 and 16, the Happy Hour message also appears.

5. Output:
```
Inside the function: Guest
In main: Andi
```

When we call `changeName(name)`, Java gives the function a **copy** of the value `"Andi"`, not the variable itself. This is called **pass by value**. Inside the function, `name = "Guest"` only changes the **copy**. The variable `name` in main is a different variable, so it still says `"Andi"`.

So a parameter is **not the same** as the variable in main, even if they have the same name. A parameter is a **new local variable** that only lives inside the function and disappears when the function ends. It's like photocopying a paper: if you write on the copy, the original paper doesn't change.

***
## Experiment 3: Creating a Function with a Return Value

<font color=E11A45><b>Question:</b></font>
1. State the return type and the parameters of the function `calculateTotalPrice08`, and explain what each parameter means in the context of the cafe program. Compare it with the `Menu()` function, which is of type void. When does a function need a return value, and when does it not?
2. Do the following two experiments, then compare the results:
    - a. Call `calculateTotalPrice08` without storing its return value in the variable `totalPayment`.
    - b. Delete the line `return totalPrice;` and then compile.

Which one causes an error and which one does not? What can you conclude about the rules for using return?
3. Run the program and enter menu number 7, then 0. What error appears and what causes it? Next, modify the program so that:
    - a. the user can order more than one type of menu item (for example, menu items 1 and 3 at once) and the program displays the grand total of the order;
    - b. menu numbers outside the range 1 to 6 are rejected with the message "Menu not available".
4. Create a new function `calculateDiscount(int total, String promoCode, boolean isMember)` that returns the discount amount.
    - a. If `promoCode` is "DISCOUNT50", the discount is 50%. If it is "DISCOUNT30", the discount is 30%. Otherwise, display "Invalid promo code" and apply no promo code discount.
    - b. Member customers get an additional 10% discount.
    - c. The main function displays the total price, the discount amount, and the total to be paid.

<font color=FF9C4C><b>Answer:</b></font>

1. - **Return type:** `int` (it gives back a whole number, the total price).
- **Parameters:**
    - `menuChoice` (int): the menu number the customer picks, 1 to 6. It is used to find the price in the array (`itemPrices[menuChoice - 1]`, minus 1 because the array starts from index 0).
    - `itemCount` (int): how many portions the customer orders.

`Menu()` is `void`, so it only **shows** something on the screen and gives nothing back. `calculateTotalPrice08` **calculates** a number and gives it back to main, so main can store it, show it, or use it again.

A function **needs** a return value when its result is used again later (for example a total price to add up or to give a discount). A function **doesn't need** one when its job is only to do an action, like printing a menu.

2. a. **No error.** The program compiles and runs. The function still calculates the total, but the result is just **thrown away** because nobody stores it.

b. **Error:**
```
Cafe08.java:5: error: missing return statement
    }
    ^
1 error
```
Conclusion: a function that is not `void` **must** have `return` with a value of the same type. But the code that calls the function is **free** to use the returned value or ignore it.

3. Error when entering menu 7 and menu 0 in the original program:
```
Exception in thread "main" java.lang.ArrayIndexOutOfBoundsException: Index 6 out of bounds for length 6
Exception in thread "main" java.lang.ArrayIndexOutOfBoundsException: Index -1 out of bounds for length 6
```
The array `itemPrices` has only 6 items, with index 0 to 5. Menu 7 becomes index `7 - 1 = 6`, and menu 0 becomes index `0 - 1 = -1`. Both indexes don't exist, so the program crashes.

Modified program (also contains the answer to Question 4):
```java
package week14.experiment3;

import java.util.Scanner;

public class Cafe08 {
    public static void Menu(String customerName, boolean isMember) {
        System.out.println("Welcome, " + customerName + "!");

        if (isMember) {
            System.out.println("You are a member, enjoy 10% off every purchase!");
        }

        System.out.println("===== CAFE RESTAURANT MENU =====");
        System.out.println("1. Black Coffee - Rp 15,000");
        System.out.println("2. Cappuccino - Rp 20,000");
        System.out.println("3. Latte - Rp 22,000");
        System.out.println("4. Teh Tarik - Rp 12,000");
        System.out.println("5. Toast - Rp 10,000");
        System.out.println("6. Fried Noodles - Rp 18,000");
        System.out.println("================================");
        System.out.println("Please choose the menu you would like.");
    }

    public static int calculateTotalPrice08(int menuChoice, int itemCount) {
        int[] itemPrices = {15000, 20000, 22000, 12000, 10000, 18000};

        int totalPrice = itemPrices[menuChoice - 1] * itemCount;
        return totalPrice;
    }

    // Question 4: returns the discount amount in rupiah
    public static int calculateDiscount(int total, String promoCode, boolean isMember) {
        int discountPercent = 0;

        if (promoCode.equals("DISCOUNT50")) {
            discountPercent = 50;
        } else if (promoCode.equals("DISCOUNT30")) {
            discountPercent = 30;
        } else {
            System.out.println("Invalid promo code");
        }

        if (isMember) {
            discountPercent += 10;
        }

        // multiply first, then divide, so the result is not cut to 0
        return total * discountPercent / 100;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean isMember = true;
        Menu("Andi", isMember);

        int grandTotal = 0;
        while (true) {
            System.out.print("\nEnter the menu number you want to order (0 = finish): ");
            int menuChoice = sc.nextInt();

            if (menuChoice == 0) {
                break;
            }
            if (menuChoice < 1 || menuChoice > 6) {
                System.out.println("Menu not available");
                continue;
            }

            System.out.print("Enter the number of items you want to order: ");
            int itemCount = sc.nextInt();

            int totalPayment = calculateTotalPrice08(menuChoice, itemCount);
            System.out.println("Price for this item: Rp" + totalPayment);
            grandTotal += totalPayment;
        }

        System.out.println("\nGrand total of your order: Rp" + grandTotal);

        System.out.print("Enter promo code: ");
        String promoCode = sc.next();
        int discount = calculateDiscount(grandTotal, promoCode, isMember);

        System.out.println("Total price   : Rp" + grandTotal);
        System.out.println("Discount      : Rp" + discount);
        System.out.println("Total to pay  : Rp" + (grandTotal - discount));
        sc.close();
    }
}
```

Output (order menu 1 × 2 and menu 3 × 1, try menu 7, promo DISCOUNT50, member):
```
Welcome, Andi!
You are a member, enjoy 10% off every purchase!
===== CAFE RESTAURANT MENU =====
1. Black Coffee - Rp 15,000
2. Cappuccino - Rp 20,000
3. Latte - Rp 22,000
4. Teh Tarik - Rp 12,000
5. Toast - Rp 10,000
6. Fried Noodles - Rp 18,000
================================
Please choose the menu you would like.

Enter the menu number you want to order (0 = finish): 1
Enter the number of items you want to order: 2
Price for this item: Rp30000

Enter the menu number you want to order (0 = finish): 3
Enter the number of items you want to order: 1
Price for this item: Rp22000

Enter the menu number you want to order (0 = finish): 7
Menu not available

Enter the menu number you want to order (0 = finish): 0

Grand total of your order: Rp52000
Enter promo code: DISCOUNT50
Total price   : Rp52000
Discount      : Rp31200
Total to pay  : Rp20800
```

- a. The `while` loop lets the user order many menu items. Every price is added to `grandTotal`, and typing 0 finishes the order.
- b. Menu numbers outside 1–6 are checked **before** the function is called, so the program shows "Menu not available" instead of crashing.

4. The function `calculateDiscount` is in the code above.
- The promo code gives 50% or 30%. Any other code prints "Invalid promo code" and gives 0%.
- If the customer is a member, we add 10% more.
- We calculate `total * discountPercent / 100`, **multiplying first**. If we wrote `discountPercent / 100 * total`, then `60 / 100` in `int` becomes `0`, and the discount would always be 0.

Check with DISCOUNT50 + member: 50% + 10% = 60%, and 60% × 52,000 = 31,200 ✔ (see the output above).

Output with an invalid promo code (member only, 10%):
```
Welcome, Andi!
You are a member, enjoy 10% off every purchase!
===== CAFE RESTAURANT MENU =====
1. Black Coffee - Rp 15,000
2. Cappuccino - Rp 20,000
3. Latte - Rp 22,000
4. Teh Tarik - Rp 12,000
5. Toast - Rp 10,000
6. Fried Noodles - Rp 18,000
================================
Please choose the menu you would like.

Enter the menu number you want to order (0 = finish): 5
Enter the number of items you want to order: 1
Price for this item: Rp10000

Enter the menu number you want to order (0 = finish): 0

Grand total of your order: Rp10000
Enter promo code: HEMAT
Invalid promo code
Total price   : Rp10000
Discount      : Rp1000
Total to pay  : Rp9000
```

***
## Experiment 4: Varargs Functions

<font color=E11A45><b>Question:</b></font>
1. Explain what the notation of the parameter `String... visitorNames` in Experiment 4 means. How many arguments can be passed to this function? Prove it by calling `listVisitors()` without any arguments: does the program produce a compile-time error, a run-time error, or does it still run? What is the output?
2. Inside the function, `visitorNames` is treated as an array. Prove this in the following two ways:
    - a. Modify the `listVisitors` function using a for-each loop.
    - b. Run the calls in the following code snippet:
```java
String[] guests = {"Ali", "Budi", "Citra"};
listVisitors(guests);
```
What can you conclude about the relationship between a varargs parameter and an array?

3. Change the function to `listVisitors(int tableNumber, String... visitorNames)` so that it displays the table number along with the visitor list. Then try changing its declaration to the following two forms, and compile:
    - a. `(String... visitorNames, int tableNumber)`
    - b. `(String... visitorNames, int... tableNumber)`

Based on the results, state two rules for writing varargs parameters in Java.
4. Create a function `calculateTotalPurchase(int... prices)` that returns the sum of all the prices passed to it. Test the function with 1, 3, and 5 arguments, then display the results in the main function.

<font color=FF9C4C><b>Answer:</b></font>

1. The three dots `...` mean **varargs** (variable arguments). The function can receive **any number** of `String` arguments: 0, 1, 2, or as many as we want. Java collects all of them into one array named `visitorNames`.

Calling `listVisitors()` with no arguments gives **no compile error and no run-time error**. The program still runs. The output is:
```
Visitor Name List:
```
Only the title is printed, because `visitorNames` is an **empty array** (its length is 0), so the loop doesn't run at all.

2. a. Using for-each:
```java
for (String name : visitorNames) {
    System.out.println("- " + name);
}
```
For-each only works on arrays (and collections), and it works here, so `visitorNames` is an array.

b. `listVisitors(guests);` runs without error and prints Ali, Budi, and Citra (see "Table 4" in the output below).

Conclusion: a varargs parameter **is really an array**. We can send the values one by one (`"Ali", "Budi"`) or send a ready-made array. Varargs is just an easier way to write it, so we don't have to make an array first.

3. Both changed declarations give the **same error**:
```
V.java:2: error: varargs parameter must be the last parameter
    static void listVisitors(String... visitorNames, int tableNumber) { }
                                       ^
1 error
V.java:2: error: varargs parameter must be the last parameter
    static void listVisitors(String... visitorNames, int... tableNumber) { }
                                       ^
1 error
```
Two rules for varargs:
- The varargs parameter **must be the last** parameter.
- A function can have **only one** varargs parameter.

The reason: Java would not know where the visitor names end and where the table number starts.

4. Final code (with table number, for-each, and `calculateTotalPurchase`):
```java
package week14.experiment4;

public class CafeVisitors08 {
    // Question 2a and 3: varargs parameter with a for-each loop and a table number
    static void listVisitors(int tableNumber, String... visitorNames) {
        System.out.println("Table " + tableNumber + " - Visitor Name List:");
        for (String name : visitorNames) {
            System.out.println("- " + name);
        }
    }

    // Question 4: sum of all prices
    static int calculateTotalPurchase(int... prices) {
        int total = 0;
        for (int price : prices) {
            total += price;
        }
        return total;
    }

    public static void main(String[] args) {
        listVisitors(1, "Ali", "Budi", "Citra");
        listVisitors(2, "Andi");
        listVisitors(3, "Doni", "Eti", "Fahmi", "Galih");

        String[] guests = {"Ali", "Budi", "Citra"};
        listVisitors(4, guests);

        System.out.println();
        System.out.println("Total (1 item) : Rp" + calculateTotalPurchase(15000));
        System.out.println("Total (3 items): Rp" + calculateTotalPurchase(15000, 20000, 22000));
        System.out.println("Total (5 items): Rp" + calculateTotalPurchase(15000, 20000, 22000, 12000, 10000));
    }
}
```

Output:
```
Table 1 - Visitor Name List:
- Ali
- Budi
- Citra
Table 2 - Visitor Name List:
- Andi
Table 3 - Visitor Name List:
- Doni
- Eti
- Fahmi
- Galih
Table 4 - Visitor Name List:
- Ali
- Budi
- Citra

Total (1 item) : Rp15000
Total (3 items): Rp57000
Total (5 items): Rp79000
```

Check: 15,000 + 20,000 + 22,000 = 57,000 ✔ and 57,000 + 12,000 + 10,000 = 79,000 ✔.

***
## Experiment 5: Writing Programs with Functions versus Without Functions

Version **without** functions:
```java
package week14.experiment5;

import java.util.Scanner;

public class CuboidCalculatorNoFunction08 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int length, width, height, area, volume;

        System.out.println("Enter the length");
        length = input.nextInt();

        System.out.println("Enter the width");
        width = input.nextInt();

        System.out.println("Enter the height");
        height = input.nextInt();

        area = length * width;
        System.out.println("The area of the rectangle is " + area);
        volume = length * width * height;
        System.out.println("The volume of the cuboid is " + volume);

        input.close();
    }
}
```

<font color=557945><b>Output:</b></font>

```
Enter the length
4
Enter the width
3
Enter the height
5
The area of the rectangle is 12
The volume of the cuboid is 60
```

Version **with** functions (including the answer to Question 4):
```java
package week14.experiment5;

import java.util.Scanner;

public class CuboidCalculator08 {
    static int calculateArea(int length, int width) {
        int area = length * width;
        return area;
    }

    static int calculateVolume(int height, int a, int b) {
        int volume = calculateArea(a, b) * height;
        return volume;
    }

    // Question 4: surface area = 2 x (top + front + side)
    static int calculateCuboidSurfaceArea(int length, int width, int height) {
        return 2 * (calculateArea(length, width)
                  + calculateArea(length, height)
                  + calculateArea(width, height));
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int length, width, height, area, volume;

        System.out.println("Enter the length");
        length = input.nextInt();

        System.out.println("Enter the width");
        width = input.nextInt();

        System.out.println("Enter the height");
        height = input.nextInt();

        area = calculateArea(length, width);
        System.out.println("The area of the rectangle is " + area);

        volume = calculateVolume(height, length, width);
        System.out.println("The volume of the cuboid is " + volume);

        // Question 4: three cuboids of different sizes
        System.out.println();
        for (int i = 1; i <= 3; i++) {
            System.out.println("Cuboid " + i);
            System.out.print("  Length: ");
            int l = input.nextInt();
            System.out.print("  Width : ");
            int w = input.nextInt();
            System.out.print("  Height: ");
            int h = input.nextInt();
            System.out.println("  Surface area: " + calculateCuboidSurfaceArea(l, w, h));
            System.out.println("  Volume      : " + calculateVolume(h, l, w));
        }
        input.close();
    }
}
```

<font color=557945><b>Output:</b></font>

```
Enter the length
4
Enter the width
3
Enter the height
5
The area of the rectangle is 12
The volume of the cuboid is 60

Cuboid 1
  Length: 4
  Width : 3
  Height: 5
  Surface area: 94
  Volume      : 60
Cuboid 2
  Length: 2
  Width : 2
  Height: 2
  Surface area: 24
  Volume      : 8
Cuboid 3
  Length: 10
  Width : 6
  Height: 3
  Surface area: 216
  Volume      : 180
```

Validation: area = 4 × 3 = 12 ✔, volume = 4 × 3 × 5 = 60 ✔.

<font color=E11A45><b>Question:</b></font>
1. Run the program `CuboidCalculator08` in both the version without functions and the version with functions, using the input length = 4, width = 3, and height = 5. Is the output the same? Describe the execution order in the version with functions, from the moment the program starts until the area of the rectangle and the volume of the cuboid are displayed, including when the `calculateArea` function is called from inside `calculateVolume`.
2. Look at the following program. Without running it, write down the output of the program, then run it to check your answer. Explain the order of function calls that occurs on lines 18 to 21.
```java
public class FunctionTrace {
    static int multiplyByTwo(int x) {
        return x * 2;
    }

    static int add(int a, int b) {
        return a + b;
    }

    static void display(int n) {
        for (int i = n; i > 0; i -= 2) {
            System.out.print(i + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        int a = multiplyByTwo(3);
        int b = add(a, multiplyByTwo(1));
        display(b);
        display(add(b, -a) + 1);
    }
}
```
3. The `calculateVolume` function is declared with the parameter order `(int height, int a, int b)` and called with `calculateVolume(height, length, width)`. If the call is changed to `calculateVolume(length, width, height)`, is the result different? Why? Give one other example of a function whose result becomes wrong if the order of its arguments is swapped. Can the compiler detect such a mistake? Compare it with the call `Menu(true, "Andi")` in Experiment 2.
4. Add the function `calculateCuboidSurfaceArea(int length, int width, int height)` that makes use of the `calculateArea` function. Then use the program to calculate the surface area and volume of 3 cuboids of different sizes. Compare it with doing the same thing in the version without functions: which version has more concise code and is easier to fix if a formula is wrong? Explain why.

<font color=FF9C4C><b>Answer:</b></font>

1. Yes, the output is the **same** in both versions: area 12 and volume 60 (see the outputs above).

Execution order in the version with functions:
1. The program starts from `main` and makes the `Scanner`.
2. It asks for length, width, and height. We type 4, 3, 5.
3. `area = calculateArea(4, 3)` → the program jumps to `calculateArea`, calculates 4 × 3 = 12, returns 12, and goes back to main. `area` is 12 and is printed.
4. `volume = calculateVolume(5, 4, 3)` → the program jumps to `calculateVolume` with height = 5, a = 4, b = 3.
5. Inside `calculateVolume`, it calls `calculateArea(4, 3)` → jumps again to `calculateArea`, gets 12, and goes back to `calculateVolume`.
6. `calculateVolume` calculates 12 × 5 = 60 and returns 60 to main.
7. Main stores 60 in `volume`, prints it, closes the Scanner, and the program ends.

So there is a function **inside** a function: main → calculateVolume → calculateArea → back to calculateVolume → back to main.

2. My prediction (and the real output is the same):
```
8 6 4 2 
3 1
```

Order of function calls:
- **Line 18:** `multiplyByTwo(3)` returns 6, so `a = 6`.
- **Line 19:** first the inner call `multiplyByTwo(1)` returns 2, then `add(6, 2)` returns 8, so `b = 8`. (The inner function always runs first.)
- **Line 20:** `display(8)` prints from 8 down, minus 2 each time, while it is more than 0: `8 6 4 2`.
- **Line 21:** first `add(8, -6)` returns 2, then `2 + 1 = 3`, then `display(3)` prints `3 1`.

3. No, the result is **not different**, because the volume is `length × width × height`, and multiplication can be done in any order (4 × 3 × 5 = 5 × 4 × 3 = 60). Only the meaning of the names becomes wrong (`height` gets the length), but the number is still correct.

Example where swapping is wrong: a function `divide(int a, int b)` that returns `a / b`. `divide(10, 2)` = 5, but `divide(2, 10)` = 0. Another example: `calculateTotalPrice08(menuChoice, itemCount)`: `(1, 3)` means 3 Black Coffees = Rp45,000, but `(3, 1)` means 1 Latte = Rp22,000.

The compiler **cannot** find this mistake, because all the arguments are `int`, so the types still match. It only checks types, not meaning. In `Menu(true, "Andi")`, the types are different (`boolean` and `String`), so the compiler **can** find the mistake and shows an error. That's why we must be careful with the order when parameters have the same type.

4. The function (in the code above):
```java
static int calculateCuboidSurfaceArea(int length, int width, int height) {
    return 2 * (calculateArea(length, width)
              + calculateArea(length, height)
              + calculateArea(width, height));
}
```
Results for 3 cuboids (see the output above): 4×3×5 → surface 94, volume 60; 2×2×2 → surface 24, volume 8; 10×6×3 → surface 216, volume 180.

The version **with functions** is shorter and easier to fix. Without functions, we must write the surface area and volume formulas again for **every cuboid** (3 times). If the formula is wrong, we must fix it in 3 places and might forget one. With functions, the formula is written **only once**, and we just call it with a loop. If the formula is wrong, we fix it in one place and all the results become correct.

***
## ASSIGNMENT

### Assignment 1: Cube & Square Pyramid (attendance number 08 → even)

<font color=8E44AD><b>Task:</b></font>
Create a class `CubePyramid08` with the functions `squareArea(int s)`, `cubeVolume(int s)`, `cubeSurfaceArea(int s)` which calls `squareArea`, and `squarePyramidVolume(int s, int h)` which calls `squareArea` and returns a `double` (volume = base area × height ÷ 3) without truncating the result. The main function repeatedly shows a menu, reads the input, calls the right function, and stops when the user chooses 0.

<font color=D9361E><b>Code:</b></font>

```java
package week14.assignment;

import java.util.Scanner;

public class CubePyramid08 {
    static int squareArea(int s) {
        return s * s;
    }

    static int cubeVolume(int s) {
        return squareArea(s) * s;
    }

    static int cubeSurfaceArea(int s) {
        return 6 * squareArea(s);
    }

    static double squarePyramidVolume(int s, int h) {
        // 3.0 makes it a double division, so the result is not truncated
        return squareArea(s) * h / 3.0;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n=== CUBE & SQUARE PYRAMID CALCULATOR ===");
            System.out.println("1. Square area");
            System.out.println("2. Cube volume");
            System.out.println("3. Cube surface area");
            System.out.println("4. Square pyramid volume");
            System.out.println("0. Exit");
            System.out.print("Choose: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Side (s): ");
                    int s1 = sc.nextInt();
                    System.out.println("Square area = " + squareArea(s1));
                    break;
                case 2:
                    System.out.print("Side (s): ");
                    int s2 = sc.nextInt();
                    System.out.println("Cube volume = " + cubeVolume(s2));
                    break;
                case 3:
                    System.out.print("Side (s): ");
                    int s3 = sc.nextInt();
                    System.out.println("Cube surface area = " + cubeSurfaceArea(s3));
                    break;
                case 4:
                    System.out.print("Base side (s): ");
                    int s4 = sc.nextInt();
                    System.out.print("Height (h): ");
                    int h = sc.nextInt();
                    System.out.printf("Square pyramid volume = %.2f%n", squarePyramidVolume(s4, h));
                    break;
                case 0:
                    System.out.println("Thank you!");
                    break;
                default:
                    System.out.println("Choice not available");
            }
        } while (choice != 0);

        sc.close();
    }
}
```

<font color=557945><b>Output:</b></font>

```

=== CUBE & SQUARE PYRAMID CALCULATOR ===
1. Square area
2. Cube volume
3. Cube surface area
4. Square pyramid volume
0. Exit
Choose: 1
Side (s): 5
Square area = 25

=== CUBE & SQUARE PYRAMID CALCULATOR ===
1. Square area
2. Cube volume
3. Cube surface area
4. Square pyramid volume
0. Exit
Choose: 2
Side (s): 4
Cube volume = 64

=== CUBE & SQUARE PYRAMID CALCULATOR ===
1. Square area
2. Cube volume
3. Cube surface area
4. Square pyramid volume
0. Exit
Choose: 3
Side (s): 4
Cube surface area = 96

=== CUBE & SQUARE PYRAMID CALCULATOR ===
1. Square area
2. Cube volume
3. Cube surface area
4. Square pyramid volume
0. Exit
Choose: 4
Base side (s): 4
Height (h): 5
Square pyramid volume = 26.67

=== CUBE & SQUARE PYRAMID CALCULATOR ===
1. Square area
2. Cube volume
3. Cube surface area
4. Square pyramid volume
0. Exit
Choose: 9
Choice not available

=== CUBE & SQUARE PYRAMID CALCULATOR ===
1. Square area
2. Cube volume
3. Cube surface area
4. Square pyramid volume
0. Exit
Choose: 0
Thank you!
```

`cubeVolume`, `cubeSurfaceArea`, and `squarePyramidVolume` all call `squareArea`. The pyramid volume uses `/ 3.0`, so 4 × 4 × 5 ÷ 3 = 26.67 and not 26.

### Assignment 2: Waste Bank

<font color=8E44AD><b>Task:</b></font>
Create a class `WasteBank08` with the functions `inputDeposits` (returns `double[]`), `displayDeposits`, `totalDeposits` (returns `double`), `calculateBalance` (weight × price per kg, Rp3,000/kg), `topDepositor` (returns the index of the biggest deposit), and `main` that reads N and calls all the functions.

<font color=D9361E><b>Code:</b></font>

```java
package week14.assignment;

import java.util.Scanner;

public class WasteBank08 {
    static Scanner sc = new Scanner(System.in);

    static double[] inputDeposits(int n) {
        double[] deposits = new double[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Deposit weight of customer " + (i + 1) + " (kg): ");
            deposits[i] = sc.nextDouble();
        }
        return deposits;
    }

    static void displayDeposits(double[] deposits) {
        System.out.println("\n=== Deposit List ===");
        for (int i = 0; i < deposits.length; i++) {
            System.out.println("Customer " + (i + 1) + ": " + deposits[i] + " kg");
        }
    }

    static double totalDeposits(double[] deposits) {
        double total = 0;
        for (double weight : deposits) {
            total += weight;
        }
        return total;
    }

    static double calculateBalance(double weight, double pricePerKg) {
        return weight * pricePerKg;
    }

    static int topDepositor(double[] deposits) {
        int topIndex = 0;
        for (int i = 1; i < deposits.length; i++) {
            if (deposits[i] > deposits[topIndex]) {
                topIndex = i;
            }
        }
        return topIndex;
    }

    public static void main(String[] args) {
        final double PRICE_PER_KG = 3000;

        System.out.print("Number of customers (N): ");
        int n = sc.nextInt();

        double[] deposits = inputDeposits(n);
        displayDeposits(deposits);

        System.out.println("\n=== Balance per Customer (Rp3,000/kg) ===");
        for (int i = 0; i < deposits.length; i++) {
            System.out.printf("Customer %d: Rp%,.0f%n", (i + 1), calculateBalance(deposits[i], PRICE_PER_KG));
        }

        double total = totalDeposits(deposits);
        System.out.println("\nTotal deposits: " + total + " kg");
        System.out.printf("Total balance : Rp%,.0f%n", calculateBalance(total, PRICE_PER_KG));

        int top = topDepositor(deposits);
        System.out.println("Top depositor : Customer " + (top + 1) + " (" + deposits[top] + " kg)");
        sc.close();
    }
}
```

<font color=557945><b>Output:</b></font>

```
Number of customers (N): 4
Deposit weight of customer 1 (kg): 2.5
Deposit weight of customer 2 (kg): 7
Deposit weight of customer 3 (kg): 4.25
Deposit weight of customer 4 (kg): 3

=== Deposit List ===
Customer 1: 2.5 kg
Customer 2: 7.0 kg
Customer 3: 4.25 kg
Customer 4: 3.0 kg

=== Balance per Customer (Rp3,000/kg) ===
Customer 1: Rp7,500
Customer 2: Rp21,000
Customer 3: Rp12,750
Customer 4: Rp9,000

Total deposits: 16.75 kg
Total balance : Rp50,250
Top depositor : Customer 2 (7.0 kg)
```

Check: 2.5 + 7 + 4.25 + 3 = 16.75 kg, and 16.75 × 3,000 = Rp50,250 ✔.

### Assignment 3a: Laundry Summary

<font color=8E44AD><b>Task:</b></font>
Create a class `LaundrySummary08` that stores the laundry data in a 2D array (4 services × 6 days), with 1D arrays for the service names and prices. Create functions to input the data, display the table, `totalPerService`, display the service with the highest total, `busiestDay`, and calculate the income of every service and the total income.

<font color=D9361E><b>Code:</b></font>

```java
package week14.assignment;

import java.util.Scanner;

public class LaundrySummary08 {
    static Scanner sc = new Scanner(System.in);
    static String[] services = {"Wash & Dry", "Wash & Iron", "Iron Only", "Express"};
    static int[] pricePerKg = {6000, 8000, 5000, 12000};
    static String[] days = {"Mon", "Tue", "Wed", "Thu", "Fri", "Sat"};

    static void inputData(int[][] data) {
        for (int i = 0; i < services.length; i++) {
            System.out.println("Service: " + services[i]);
            for (int j = 0; j < days.length; j++) {
                System.out.print("  " + days[j] + " (kg): ");
                data[i][j] = sc.nextInt();
            }
        }
    }

    static void displayTable(int[][] data) {
        System.out.println("\n=== LAUNDRY DATA (kg) ===");
        System.out.printf("%-12s %-9s", "Service", "Price/kg");
        for (String day : days) {
            System.out.printf("%5s", day);
        }
        System.out.println();
        for (int i = 0; i < services.length; i++) {
            System.out.printf("%-12s Rp%-7d", services[i], pricePerKg[i]);
            for (int j = 0; j < days.length; j++) {
                System.out.printf("%5d", data[i][j]);
            }
            System.out.println();
        }
    }

    static int totalPerService(int[][] data, int serviceIndex) {
        int total = 0;
        for (int j = 0; j < data[serviceIndex].length; j++) {
            total += data[serviceIndex][j];
        }
        return total;
    }

    static void displayHighestService(int[][] data) {
        int maxIndex = 0;
        for (int i = 1; i < data.length; i++) {
            if (totalPerService(data, i) > totalPerService(data, maxIndex)) {
                maxIndex = i;
            }
        }
        System.out.println("\nService with the highest total weight: "
                + services[maxIndex] + " (" + totalPerService(data, maxIndex) + " kg)");
    }

    static int busiestDay(int[][] data) {
        int busiest = 0;
        int maxTotal = 0;
        for (int j = 0; j < data[0].length; j++) {
            int dayTotal = 0;
            for (int i = 0; i < data.length; i++) {
                dayTotal += data[i][j];
            }
            if (dayTotal > maxTotal) {
                maxTotal = dayTotal;
                busiest = j;
            }
        }
        return busiest;
    }

    static void displayIncome(int[][] data) {
        System.out.println("\n=== INCOME PER SERVICE (6 days) ===");
        long totalIncome = 0;
        for (int i = 0; i < services.length; i++) {
            long income = (long) totalPerService(data, i) * pricePerKg[i];
            totalIncome += income;
            System.out.printf("%-12s : %3d kg x Rp%,d = Rp%,d%n",
                    services[i], totalPerService(data, i), pricePerKg[i], income);
        }
        System.out.printf("Total income : Rp%,d%n", totalIncome);
    }

    public static void main(String[] args) {
        int[][] data = new int[services.length][days.length];

        inputData(data);
        displayTable(data);

        System.out.println("\n=== TOTAL PER SERVICE ===");
        for (int i = 0; i < services.length; i++) {
            System.out.println(services[i] + ": " + totalPerService(data, i) + " kg");
        }

        displayHighestService(data);
        System.out.println("Busiest day: " + days[busiestDay(data)]);
        displayIncome(data);
        sc.close();
    }
}
```

<font color=557945><b>Output:</b></font>

```
Service: Wash & Dry
  Mon (kg): 12
  Tue (kg): 15
  Wed (kg): 10
  Thu (kg): 18
  Fri (kg): 20
  Sat (kg): 25
Service: Wash & Iron
  Mon (kg): 20
  Tue (kg): 18
  Wed (kg): 22
  Thu (kg): 15
  Fri (kg): 30
  Sat (kg): 35
Service: Iron Only
  Mon (kg): 8
  Tue (kg): 5
  Wed (kg): 10
  Thu (kg): 7
  Fri (kg): 6
  Sat (kg): 12
Service: Express
  Mon (kg): 3
  Tue (kg): 6
  Wed (kg): 2
  Thu (kg): 5
  Fri (kg): 8
  Sat (kg): 10

=== LAUNDRY DATA (kg) ===
Service      Price/kg   Mon  Tue  Wed  Thu  Fri  Sat
Wash & Dry   Rp6000      12   15   10   18   20   25
Wash & Iron  Rp8000      20   18   22   15   30   35
Iron Only    Rp5000       8    5   10    7    6   12
Express      Rp12000      3    6    2    5    8   10

=== TOTAL PER SERVICE ===
Wash & Dry: 100 kg
Wash & Iron: 140 kg
Iron Only: 48 kg
Express: 34 kg

Service with the highest total weight: Wash & Iron (140 kg)
Busiest day: Sat

=== INCOME PER SERVICE (6 days) ===
Wash & Dry   : 100 kg x Rp6,000 = Rp600,000
Wash & Iron  : 140 kg x Rp8,000 = Rp1,120,000
Iron Only    :  48 kg x Rp5,000 = Rp240,000
Express      :  34 kg x Rp12,000 = Rp408,000
Total income : Rp2,368,000
```

Check: the busiest day is Saturday (25 + 35 + 12 + 10 = 82 kg), and Wash & Iron has the highest total (140 kg).

### Assignment 3b: Laundry Summary with User Input

<font color=8E44AD><b>Task:</b></font>
Modify the program from 3a so that the number of services, the number of days, the service names, and the prices per kg are read from user input. The days are shown as Day 1, Day 2, and so on.

<font color=D9361E><b>Code:</b></font>

```java
package week14.assignment;

import java.util.Scanner;

public class LaundrySummaryDynamic08 {
    static Scanner sc = new Scanner(System.in);

    static void inputServices(String[] services, int[] pricePerKg) {
        for (int i = 0; i < services.length; i++) {
            System.out.print("Name of service " + (i + 1) + ": ");
            services[i] = sc.nextLine();
            System.out.print("Price per kg of " + services[i] + ": ");
            pricePerKg[i] = sc.nextInt();
            sc.nextLine(); // clear the Enter key
        }
    }

    static void inputData(int[][] data, String[] services) {
        for (int i = 0; i < data.length; i++) {
            System.out.println("Service: " + services[i]);
            for (int j = 0; j < data[i].length; j++) {
                System.out.print("  Day " + (j + 1) + " (kg): ");
                data[i][j] = sc.nextInt();
            }
        }
    }

    static void displayTable(int[][] data, String[] services, int[] pricePerKg) {
        System.out.println("\n=== LAUNDRY DATA (kg) ===");
        System.out.printf("%-12s %-9s", "Service", "Price/kg");
        for (int j = 0; j < data[0].length; j++) {
            System.out.printf("%7s", "Day " + (j + 1));
        }
        System.out.println();
        for (int i = 0; i < data.length; i++) {
            System.out.printf("%-12s Rp%-7d", services[i], pricePerKg[i]);
            for (int j = 0; j < data[i].length; j++) {
                System.out.printf("%7d", data[i][j]);
            }
            System.out.println();
        }
    }

    static int totalPerService(int[][] data, int serviceIndex) {
        int total = 0;
        for (int j = 0; j < data[serviceIndex].length; j++) {
            total += data[serviceIndex][j];
        }
        return total;
    }

    static void displayHighestService(int[][] data, String[] services) {
        int maxIndex = 0;
        for (int i = 1; i < data.length; i++) {
            if (totalPerService(data, i) > totalPerService(data, maxIndex)) {
                maxIndex = i;
            }
        }
        System.out.println("\nService with the highest total weight: " + services[maxIndex] + " (" + totalPerService(data, maxIndex) + " kg)");
    }

    static int busiestDay(int[][] data) {
        int busiest = 0;
        int maxTotal = 0;
        for (int j = 0; j < data[0].length; j++) {
            int dayTotal = 0;
            for (int i = 0; i < data.length; i++) {
                dayTotal += data[i][j];
            }
            if (dayTotal > maxTotal) {
                maxTotal = dayTotal;
                busiest = j;
            }
        }
        return busiest;
    }

    static void displayIncome(int[][] data, String[] services, int[] pricePerKg) {
        System.out.println("\n=== INCOME PER SERVICE ===");
        long totalIncome = 0;
        for (int i = 0; i < data.length; i++) {
            long income = (long) totalPerService(data, i) * pricePerKg[i];
            totalIncome += income;
            System.out.printf("%-12s : %3d kg x Rp%,d = Rp%,d%n",
                    services[i], totalPerService(data, i), pricePerKg[i], income);
        }
        System.out.printf("Total income : Rp%,d%n", totalIncome);
    }

    public static void main(String[] args) {
        System.out.print("Number of services: ");
        int numServices = sc.nextInt();
        System.out.print("Number of days: ");
        int numDays = sc.nextInt();
        sc.nextLine(); // clear the Enter key

        String[] services = new String[numServices];
        int[] pricePerKg = new int[numServices];
        int[][] data = new int[numServices][numDays];

        inputServices(services, pricePerKg);
        inputData(data, services);
        displayTable(data, services, pricePerKg);

        System.out.println("\n=== TOTAL PER SERVICE ===");
        for (int i = 0; i < numServices; i++) {
            System.out.println(services[i] + ": " + totalPerService(data, i) + " kg");
        }

        displayHighestService(data, services);
        System.out.println("Busiest day: Day " + (busiestDay(data) + 1));
        displayIncome(data, services, pricePerKg);
        sc.close();
    }
}
```

<font color=557945><b>Output:</b></font>

```
Number of services: 3
Number of days: 4
Name of service 1: Wash & Dry
Price per kg of Wash & Dry: 6000
Name of service 2: Iron Only
Price per kg of Iron Only: 5000
Name of service 3: Express
Price per kg of Express: 12000
Service: Wash & Dry
  Day 1 (kg): 10
  Day 2 (kg): 12
  Day 3 (kg): 8
  Day 4 (kg): 15
Service: Iron Only
  Day 1 (kg): 4
  Day 2 (kg): 6
  Day 3 (kg): 5
  Day 4 (kg): 3
Service: Express
  Day 1 (kg): 2
  Day 2 (kg): 5
  Day 3 (kg): 7
  Day 4 (kg): 4

=== LAUNDRY DATA (kg) ===
Service      Price/kg   Day 1  Day 2  Day 3  Day 4
Wash & Dry   Rp6000        10     12      8     15
Iron Only    Rp5000         4      6      5      3
Express      Rp12000        2      5      7      4

=== TOTAL PER SERVICE ===
Wash & Dry: 45 kg
Iron Only: 18 kg
Express: 18 kg

Service with the highest total weight: Wash & Dry (45 kg)
Busiest day: Day 2

=== INCOME PER SERVICE ===
Wash & Dry   :  45 kg x Rp6,000 = Rp270,000
Iron Only    :  18 kg x Rp5,000 = Rp90,000
Express      :  18 kg x Rp12,000 = Rp216,000
Total income : Rp576,000
```

The arrays are now made **after** the user types the sizes (`new int[numServices][numDays]`), and every loop uses `.length`, so the program works for any number of services and days.
