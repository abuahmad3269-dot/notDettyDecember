const prompt = require('prompt-sync')();

let userInput = prompt("How many packages were you able to deliver: ");
let result = logisticsCalculator(userInput);
console.log(result);



function logisticsCalculator(userInput) {
let normalPay = 5000;
let totalPay = 0;

if (userInput < 0 || userInput > 100) {
  console.log("Invalid Input");
}
else if (userInput >= 70) {
     totalPay = (userInput * 500) + normalPay;
    }
else if (userInput >= 60 && userInput <= 69 ) {
     totalPay = (userInput * 250) + normalPay;
    }
else if (userInput >= 50 && userInput <= 59 ) {
     totalPay = (userInput * 200) + normalPay;
    }
else if ( userInput < 50 ) {
     totalPay = (userInput * 160) + normalPay;
    }
return ("Your total pay for delivering " + userInput + " packages is " + totalPay );
}
