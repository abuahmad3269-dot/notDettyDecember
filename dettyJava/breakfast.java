import java.util.Scanner;

public class Uppercase {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a lowercase string: ");
        String string = scanner.nextLine();
        String uppercase = string.toUpperCase();
        System.out.print("Uppercase: " + uppercase);
    }
}


