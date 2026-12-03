const prompt = require('prompt-sync')();

let balance = 1000;

while (true) {

    console.log("\n===== ATM MENU =====");
    console.log("1. Check Balance");
    console.log("2. Deposit Money");
    console.log("3. Withdraw Money");
    console.log("4. Exit");

    let choice = Number(prompt("Enter your choice: "));

    if (choice === 1) {

        console.log("Your balance is: ₦" + balance);

    } 
    
    else if (choice === 2) {

        let deposit = Number(prompt("Enter amount to deposit: "));

        if (deposit > 0) {
            balance = balance + deposit;

            console.log("Deposit successful!");
            console.log("New balance: ₦" + balance);
        } 
        else {
            console.log("Invalid deposit amount.");
        }

    } 
    
    else if (choice === 3) {

        let withdraw = Number(prompt("Enter amount to withdraw: "));

        if (withdraw > 0 && withdraw <= balance) {
            balance = balance - withdraw;

            console.log("Withdrawal successful!");
            console.log("Remaining balance: ₦" + balance);
        } 
        else {
            console.log("Insufficient balance or invalid amount.");
        }

    } 
    
    else if (choice === 4) {

        console.log("Thank you for using our ATM.");
        break;

    } 
    
    else {
        console.log("Invalid choice. Try again.");
    }
}
