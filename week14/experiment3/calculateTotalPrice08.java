 public static int calculateTotalPrice08(int menuChoice, int itemCount) {
    int[] itemPrices = {15000, 20000, 22000, 12000, 10000, 18000};

    int totalPrice = itemPrices[menuChoice - 1] * itemCount;
    return totalPrice;
 }