import java.util.Arrays;

public class ReverseArray {

    public static void reverseArray(int[] numbers) {

        for (int start = 0; start < numbers.length / 2; start++) {

            int end = numbers.length - 1 - start;

            int temp = numbers[start];

            numbers[start] = numbers[end];

            numbers[end] = temp;
        }
    }

    public static void main(String[] args) {

        int[] numbers = {0, 5, 10, 15, 20};

        reverseArray(numbers);

        System.out.println(Arrays.toString(numbers));
    }
}
