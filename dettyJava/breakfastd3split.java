import java.util.Scanner;

public class SplitString {

    public static String[] splitWords(String word) {

        String[] words = word.split("\\s+");

        return words;
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter a word or group of words: ");
        String word = input.nextLine();

        String[] result = splitWords(word);

        System.out.println("Words in the array:");

        for (int count = 0; count < result.length; count++) {
            System.out.println(result[count]);
        }
    }
}
