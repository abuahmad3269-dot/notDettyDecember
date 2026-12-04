public class Fibonacci {

    public static void main(String[] args) {

        int first = 0;
        int second = 1;

        System.out.println("Fibonacci numbers up to 100:");

        for (; first <= 100; ) {

            System.out.print(first + " ");

            int next = first + second;

            first = second;
            second = next;
        }
    }
}
