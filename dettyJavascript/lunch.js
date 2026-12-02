let numbers = new Array(15);
let count = 0;
let number;

console.log("Enter numbers from 1 to 15.");
console.log("Enter 22 to stop.");

number = parseInt(prompt("Enter a number:"));

while (number !== 22 && count < numbers.length) {

    if (number >= 1 && number <= 15) {
        numbers[count] = number;
        count++;
    } else {
        console.log("Invalid number!");
    }

    if (count < numbers.length) {
        number = parseInt(prompt("Enter another number:"));
    }
}

console.log("\nStar output:");

for (let row = 0; row < count; row++) {
    let line = "";
    for (let column = 1; column <= numbers[row]; column++) {
        line += "*";
    }
    console.log(line);
}

