package week14.experiment2;

public class ChangeName08 {
    public static void changeName(String name) {
        name = "Guest";
        System.out.println("Inside the function: " + name);
    }

    public static void main(String[] args) {
        String name = "Andi";
        changeName(name);
        System.out.println("In main: " + name);
    }
}
