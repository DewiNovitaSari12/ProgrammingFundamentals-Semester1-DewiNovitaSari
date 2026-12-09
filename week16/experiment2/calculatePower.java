static int calculatepower(int x,int y){
    if (y==0){
        return 1;
    }  
    else{
        return (x * calculatepower(x, y -1));
    }
}


public static void main (String[]args){
    Scanner sc = new Scanner(System.in);
    System.out.print("Number to calculate: ");
    int number = sc.nextInt();
    System.out.print("Exponent: ");
    int exponent = sc.nextInt();
    System.out.println("Result: " + calculatepower(number, exponent));

   
}

        

