import java.util.Arrays;
public class mergeSortedArray {


public static void sortArray(int[] numbers) {

    for (int count = 0; count < numbers.length; count++) {

        for (int next = count + 1; next < numbers.length; next++) {

            if (numbers[count] > numbers[next]) {

                int temp = numbers[count];

                numbers[count] = numbers[next];

                numbers[next] = temp;
            }
        }
    }
}

public static int[] mergeArrays(int[] p, int[] q) {

    int[] merged = new int[p.length + q.length];

    int count = 0;
    int next = 0;

    for (int index = 0; index < merged.length; index++) {

        if (count < p.length && next < q.length) {

            if (p[count] < q[next]) {

                merged[index] = p[count];

                count++;

            } else {

                merged[index] = q[next];

                next++;
            }

        } else if (count < p.length) {

            merged[index] = p[count];

            count++;

        } else {

            merged[index] = q[next];

            next++;
        }
    }

    return merged;
}

public static void displayArray(int[] numbers) {

    for (int count = 0; count < numbers.length; count++) {

        System.out.print(numbers[count] + " ");
    }

    System.out.println();
}

public static void main(String[] args) {

    int[] p = {16, 20, 12, 4, 8};

    int[] q = {28, 36, 32, 40, 24};

    sortArray(p);

    sortArray(q);

    System.out.println("First sorted array:");
    displayArray(p);

    System.out.println("Second sorted array:");
    displayArray(q);

    int[] result = mergeArrays(p, q);

    System.out.println("Merged sorted array:");
    displayArray(result);
}


}
