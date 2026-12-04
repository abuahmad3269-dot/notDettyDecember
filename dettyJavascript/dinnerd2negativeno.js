const prompt = require('prompt-sync')();

function countNegative(numbers) {

    let count = 0;

    for (let number = 0; number < numbers.length; number++) {

        if (numbers[number] < 0) {
            count++;
        }
    }

    return count;
}

let numbers = [];

for (let number = 0; number < 5; number++) {

    let value = Number(prompt("Enter a number: "));

    numbers.push(value);
}

let result = countNegative(numbers);

console.log("Number of negative numbers:", result);
