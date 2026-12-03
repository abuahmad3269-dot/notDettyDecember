import java.util.Scanner;

public class ATM {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int balance = 1000;
        int choice;

        while (true) {

            System.out.println("\n===== ATM MENU =====");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Exit");

            System.out.print("Enter your choice: ");
            choice = input.nextInt();

            switch (choice) {

                case 1:
                    System.out.println("Your balance is: ₦" + balance);
                    break;

                case 2:
                    System.out.print("Enter amount to deposit: ");
                    int deposit = input.nextInt();

                    if (deposit > 0) {
                        balance = balance + deposit;
                        System.out.println("Deposit successful!");
                        System.out.println("New balance: ₦" + balance);
                    } else {
                        System.out.println("Invalid deposit amount.");
                    }
                    break;

                case 3:
                    System.out.print("Enter amount to withdraw: ");
                    int withdraw = input.nextInt();

                    if (withdraw > 0 && withdraw <= balance) {
                        balance = balance - withdraw;
                        System.out.println("Withdrawal successful!");
                        System.out.println("Remaining balance: ₦" + balance);
                    } else {
                        System.out.println("Insufficient balance.");
                    }
                    break;

                case 4:
                    System.out.println("Thank you for using our ATM.");
                    return;

                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }
}
