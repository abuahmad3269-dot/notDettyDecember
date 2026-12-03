const prompt = require('prompt-sync')();

let number = Number(prompt("Enter a number: "));


let count = 0;

for (let numberToCheck = 1; numberToCheck <= number; numberToCheck++) {

    if (number % numberToCheck === 0) {
        count++;
    }
}

if (count === 2) {
    console.log(number + " is a prime number.");
} else {
    console.log(number + " is not a prime number.");
}


console.log("Prime numbers between 1 and " + number + ":");

for (let numberToCheck = 2; numberToCheck <= number; numberToCheck++) {

    let factor = 0;

    for (let factorNumber = 1; factorNumber <= numberToCheck; factorNumber++) {

        if (numberToCheck % factorNumber === 0) {
            factor++;
        }
    }

    if (factor === 2) {
        console.log(numberToCheck);
    }
}
