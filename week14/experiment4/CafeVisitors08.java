static void listVisitors(String[] visitors){
    System.out.println("=== List of Cafe Visitors ===");
    for (int i = 0; i < visitors.length; i++){
        System.out.println((i + 1) + ". " + visitors[i]);
    }
    System.out.println("==============================");
}


public static void main(String[] args) {
   listVisitors(new String[]{"Budi", "Citra"});
   listVisitors(new String[]{"Andi"});
   listVisitors(new String[]{"Dewi", "Eka", "Fajar", "Gita"});

}