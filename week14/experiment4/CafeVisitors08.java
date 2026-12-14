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
