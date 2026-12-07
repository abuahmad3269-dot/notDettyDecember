function findIndex(numbers, value) {

    for (let count = 0; count < numbers.length; count++) {

        if (numbers[count] === value) {

            return count;
        }
    }

    return -1;
}


let numbers = [10, 20, 30, 40, 50];

let value = 30;

let result = findIndex(numbers, value);

console.log("Index =", result);
