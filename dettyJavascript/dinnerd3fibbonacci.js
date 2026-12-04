let first = 0;
let second = 1;

console.log("Fibonacci numbers up to 100:");

for (; first <= 100; ) {

    console.log(first);

    let next = first + second;

    first = second;
    second = next;
}
