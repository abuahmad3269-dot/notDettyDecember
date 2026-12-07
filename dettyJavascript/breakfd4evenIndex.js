let word = "PRODUCTION";

let letters = word.split("");

for (let count = 0; count < letters.length; count += 2) {

    console.log(letters[count]);
}
