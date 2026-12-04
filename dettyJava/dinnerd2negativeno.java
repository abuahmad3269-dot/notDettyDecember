import java.util.Scanner;

public class NegativeNumbers {

    public static int countNegative(int[] numbers) {

        int count = 0;

        for (int number = 0; number < numbers.length; number++) {

            if (numbers[number] < 0) {
                count++;
            }
        }

        return count;
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int[] numbers = new int[5];

        System.out.println("Enter 5 numbers:");

        for (int number = 0; number < numbers.length; number++) {
            numbers[number] = input.nextInt();
        }

        int result = countNegative(numbers);

        System.out.println("Number of negative numbers: " + result);
    }
}
