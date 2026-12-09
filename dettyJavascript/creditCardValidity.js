const prompt = require('prompt-sync')();

// Method 1: Identify credit card type
function getCardType(number) {

    if (number.startsWith("4")) {

        return "Visa";

    } else if (number.startsWith("5")) {

        return "MasterCard";

    } else if (number.startsWith("37")) {

        return "American Express";

    } else if (number.startsWith("6")) {

        return "Discover";

    } else {

        return "Unknown";
    }
}


// Method 2: Check credit card length
function checkLength(number) {

    return number.length >= 13 && number.length <= 16;
}


// Method 3: Convert String into an integer array
function convertToArray(number) {

    let numbers = [];

    for (let count = 0; count < number.length; count++) {

        numbers.push(Number(number[count]));
    }

    return numbers;
}


// Method 4: Double every second digit from right to left
function doubleNumbers(numbers) {

    for (let count = numbers.length - 2; count >= 0; count -= 2) {

        numbers[count] = numbers[count] * 2;

        if (numbers[count] >= 10) {

            numbers[count] = Math.floor(numbers[count] / 10)
                + numbers[count] % 10;
        }
    }
}


// Method 5: Calculate sum of all elements
function sumNumbers(numbers) {

    let sum = 0;

    for (let count = 0; count < numbers.length; count++) {

        sum = sum + numbers[count];
    }

    return sum;
}


// Method 6: Check whether total is divisible by 10
function checkTotal(total) {

    return total % 10 === 0;
}


// Main program

let number = prompt("Enter credit card number: ");

let cardType = getCardType(number);

let lengthValid = checkLength(number);

let digitsOnly = /^[0-9]+$/.test(number);

let valid = false;

if (lengthValid && digitsOnly && cardType !== "Unknown") {

    let numbers = convertToArray(number);

    doubleNumbers(numbers);

    let total = sumNumbers(numbers);

    valid = checkTotal(total);
}


console.log("\n----- CREDIT CARD DETAILS -----");

console.log("Credit card type:", cardType);

console.log("Credit card number:", number);

console.log("Credit card digit length:", number.length);

if (valid) {

    console.log("Credit card validity: Valid");

} else {

    console.log("Credit card validity: Invalid");
}
