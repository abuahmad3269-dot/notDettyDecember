import java.util.Scanner;

public class PrimeNumber {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int number = input.nextInt();


        int count = 0;

        for (int numberToCheck = 1; numberToCheck <= number; numberToCheck++) {

            if (number % numberToCheck == 0) {
                count++;
            }
        }

        if (count == 2) {
            System.out.println(number + " is a prime number.");
        } else {
            System.out.println(number + " is not a prime number.");
        }

        System.out.println("Prime numbers between 1 and " + number + ":");

        for (int numberToCheck = 2; numberToCheck <= number; numberToCheck++) {

            int factor = 0;

            for (int factorNumber = 1; factorNumber <= numberToCheck; factorNumber++) {

                if (numberToCheck % factorNumber == 0) {
                    factor++;
                }
            }

            if (factor == 2) {
                System.out.print(numberToCheck + " ");
            }
        }
        
    }
}
