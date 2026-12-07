import java.util.Arrays;
public class divisibleNumbers {
    public static void main(String[] args) {

        int[] numbers = new int[100];

        int sum = 0;

        for (int count = 0; count < numbers.length; count++) {

            numbers[count] = count + 1;

            if (numbers[count] % 5 == 0) {

                sum = sum + numbers[count];
            }
        }

        System.out.println("Sum = " + sum);
    }
}
