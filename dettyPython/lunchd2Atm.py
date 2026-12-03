balance = 1000

while True:

    print("\n===== ATM MENU =====")
    print("1. Check Balance")
    print("2. Deposit Money")
    print("3. Withdraw Money")
    print("4. Exit")

    choice = int(input("Enter your choice: "))

    if choice == 1:
        print("Your balance is: ₦", balance)

    elif choice == 2:
        deposit = int(input("Enter amount to deposit: "))

        if deposit > 0:
            balance = balance + deposit
            print("Deposit successful!")
            print("New balance: ₦", balance)
        else:
            print("Invalid deposit amount.")

    elif choice == 3:
        withdraw = int(input("Enter amount to withdraw: "))

        if withdraw > 0 and withdraw <= balance:
            balance = balance - withdraw
            print("Withdrawal successful!")
            print("Remaining balance: ₦", balance)
        else:
            print("Insufficient balance.")

    elif choice == 4:
        print("Thank you for using our ATM.")
        break

    else:
        print("Invalid choice. Try again.")
