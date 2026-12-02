import java.util.Scanner;

public class UserNumber {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int[] numbers = new int[15];
        int count = 0;
        int number;

        System.out.println("Enter numbers from 1 to 15.");
        System.out.println("Enter 22 to stop.");

        System.out.print("Enter a number: ");
        number = input.nextInt();

        while (number != 22 && count < numbers.length) {

            if (number >= 1 && number <= 15) {
                numbers[count] = number;
                count++;
            } else {
                System.out.println("Invalid number!");
            }

            if (count < numbers.length) {
                System.out.print("Enter another number: ");
                number = input.nextInt();
            }
        }

        System.out.println("\nStar output:");

        for (int row = 0; row < count; row++) {

            for (int column = 1; column <= numbers[row]; column++) {
                System.out.print("*");
            }

            System.out.println();
        }

        input.close();
    }
}

