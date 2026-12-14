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
