import java.util.Scanner;

public class CreditCardNumbers {

    // Method 1: Identify credit card type
    public static String getCardType(String number) {

        if (number.startsWith("4")) {

            return "Visa";

        } else if (number.startsWith("5")) {

            return "MasterCard";

        } else if (number.startsWith("37")) {

            return "American Express";

        } else if (number.startsWith("6")) {

            return "Discover";

        } else {

            return "Unknown";
        }
    }

    // Method 2: Check credit card length
    public static boolean checkLength(String number) {

        return number.length() >= 13 && number.length() <= 16;
    }

    // Method 3: Convert String into an integer array
    public static int[] convertToArray(String number) {

        int[] numbers = new int[number.length()];

        for (int count = 0; count < number.length(); count++) {

            numbers[count] = number.charAt(count) - '0';
        }

        return numbers;
    }

    // Method 4: Double every second digit from right to left
    public static void doubleNumbers(int[] numbers) {

        for (int count = numbers.length - 2; count >= 0; count -= 2) {

            numbers[count] = numbers[count] * 2;

            if (numbers[count] >= 10) {

                numbers[count] = numbers[count] / 10
                        + numbers[count] % 10;
            }
        }
    }

    // Method 5: Calculate sum of all elements
    public static int sumNumbers(int[] numbers) {

        int sum = 0;

        for (int count = 0; count < numbers.length; count++) {

            sum = sum + numbers[count];
        }

        return sum;
    }

    // Method 6: Check whether total is divisible by 10
    public static boolean checkTotal(int total) {

        return total % 10 == 0;
    }

    // Main method
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter credit card number: ");

        String number = input.nextLine();

        String cardType = getCardType(number);

        boolean lengthValid = checkLength(number);

        boolean digitsOnly = number.matches("[0-9]+");

        boolean valid = false;

        if (lengthValid && digitsOnly && !cardType.equals("Unknown")) {

            int[] numbers = convertToArray(number);

            doubleNumbers(numbers);

            int total = sumNumbers(numbers);

            valid = checkTotal(total);
        }

        System.out.println("\n----- CREDIT CARD DETAILS -----");

        System.out.println("Credit card type: " + cardType);

        System.out.println("Credit card number: " + number);

        System.out.println("Credit card digit length: " + number.length());

        if (valid) {

            System.out.println("Credit card validity: Valid");

        } else {

            System.out.println("Credit card validity: Invalid");
        }

        input.close();
    }
}
