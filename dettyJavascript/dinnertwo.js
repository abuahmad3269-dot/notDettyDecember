const prompt = require("prompt-sync")();

let number = Number(prompt("Enter Number of guests: "));

let sapaSize = 4;
let smallSize = 6;
let bigBoys = 8;
let odogwu = 12;

let numberOfBoxes = 0;
let remaining = 0;
let price = 0;

console.log("--Enter Type of Pizza--\n" +
    "1. Sapa Size\n" +
    "2. Small Money\n" +
    "3. Big Boys\n" +
    "4. Odogwu");

let choice = Number(prompt("Enter your Choice: "));

switch (choice) {
    case 1:
        numberOfBoxes = Math.ceil(number / sapaSize);
        remaining = (numberOfBoxes * sapaSize) - number;
        price = numberOfBoxes * 2500;
        break;

    case 2:
        numberOfBoxes = Math.ceil(number / smallSize);
        remaining = (numberOfBoxes * smallSize) - number;
        price = numberOfBoxes * 2900;
        break;

    case 3:
        numberOfBoxes = Math.ceil(number / bigBoys);
        remaining = (numberOfBoxes * bigBoys) - number;
        price = numberOfBoxes * 4000;
        break;

    case 4:
        numberOfBoxes = Math.ceil(number / odogwu);
        remaining = (numberOfBoxes * odogwu) - number;
        price = numberOfBoxes * 5200;
        break;

    default:
        console.log("Invalid input");
}

if (choice >= 1 && choice <= 4) {
    console.log(
        `The Amount of boxes of pizza that should be bought is ${numberOfBoxes}
The remaining slices would be ${remaining}
The total price is ₦${price}`
    );
}
