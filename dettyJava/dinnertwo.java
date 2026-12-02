import java.util.Scanner;

public class PizzaWahala {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter Number of guests: ");
        int number = input.nextInt();

        int sapaSize = 4;
        int smallSize = 6;
        int bigBoys = 8;
        int odogwu = 12;

        int numberOfBoxes = 0;
        int remaining = 0;
        int price = 0;

        System.out.print("--Enter Type of Pizza--\n1. Sapa Size\n2. Small Money\n3. Big Boys\n4. Odogwu\nEnter your Choice: ");

        int choice = input.nextInt();

        switch (choice) {

            case 1: {
                if (number % sapaSize == 0) {
                    numberOfBoxes = number / sapaSize;
                } else {
                    numberOfBoxes = (number / sapaSize) + 1;
                }

                remaining = (numberOfBoxes * sapaSize) - number;
                price = numberOfBoxes * 2500;
                break;
            }

            case 2: {
                if (number % smallSize == 0) {
                    numberOfBoxes = number / smallSize;
                } else {
                    numberOfBoxes = (number / smallSize) + 1;
                }

                remaining = (numberOfBoxes * smallSize) - number;
                price = numberOfBoxes * 2900;
                break;
            }

            case 3: {
                if (number % bigBoys == 0) {
                    numberOfBoxes = number / bigBoys;
                } else {
                    numberOfBoxes = (number / bigBoys) + 1;
                }

                remaining = (numberOfBoxes * bigBoys) - number;
                price = numberOfBoxes * 4000;
                break;
            }

            case 4: {
                if (number % odogwu == 0) {
                    numberOfBoxes = number / odogwu;
                } else {
                    numberOfBoxes = (number / odogwu) + 1;
                }

                remaining = (numberOfBoxes * odogwu) - number;
                price = numberOfBoxes * 5200;
                break;
            }

            default: {
                System.out.println("Invalid input");
            }
        }

        if (choice >= 1 && choice <= 4) {
            System.out.printf(
                "\nThe Amount of boxes of pizza that should be bought is %d\nThe remaining slices would be %d\nThe total price is ₦%d\n",
                numberOfBoxes, remaining, price
            );
        }

        input.close();
    }
}
