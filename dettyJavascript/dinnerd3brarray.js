function reverseArray(numbers) {

    for (let start = 0; start < numbers.length / 2; start++) {

        let end = numbers.length - 1 - start;

        let temp = numbers[start];

        numbers[start] = numbers[end];

        numbers[end] = temp;
    }
}

let numbers = [0, 5, 10, 15, 20];

reverseArray(numbers);

console.log(numbers);
