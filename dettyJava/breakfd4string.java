import java.util.Arrays;
public class StringCharacters {
    public static void main(String[] args) {

        String word = "PRODUCTION";

        for (int count = 0; count < word.length(); count += 2) {

            System.out.println(word.charAt(count));
        }
    }
}
