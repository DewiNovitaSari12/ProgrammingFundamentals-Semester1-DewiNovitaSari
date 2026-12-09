 public static int calculateTotalPrice08(int menuChoice, int itemCount) {
    int[] itemPrices = {15000, 20000, 22000, 12000, 10000, 18000};

    int totalPrice = itemPrices[menuChoice - 1] * itemCount;
    return totalPrice;
 }

  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    Menu("Andi", true);

    System.out.print("\nEnter the menu number you want to order: ");
    int menuChoice = sc.nextInt();
    System.out.print("Enter the number of items you want to order: ");
    int itemCount = sc.nextInt();

    int totalPayment = calculateTotalPrice08(menuChoice, itemCount);

    System.out.println("Total price for your order: Rp" + totalPayment);
 }

  private static void Menu(String string, boolean b) {
    // TODO Auto-generated method stub
    throw new UnsupportedOperationException("Unimplemented method 'Menu'");
}


