const prompt = require('prompt-sync')();

let secretNumber = 17;
let guess = 0;

console.log("===== GUESSING GAME =====");
console.log("Guess the secret number:");

while (guess !== secretNumber) {

    guess = Number(prompt("Enter your guess: "));

    if (guess < secretNumber) {
        console.log("Too low! Try again.");

    } else if (guess > secretNumber) {
        console.log("Too high! Try again.");

    } else {
        console.log("Congratulations! You guessed correctly.");
        console.log("Secret number: " + secretNumber);
    }
}
