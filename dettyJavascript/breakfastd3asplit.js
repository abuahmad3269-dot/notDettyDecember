const prompt = require("prompt-sync")();
function splitWords(word) {
    
    if (!word) return [];

    let words = word.trim().split(/\s+/);

    return words;
}

let word = prompt("Enter words: ");

let result = splitWords(word);

console.log("Words in the array:");

for (let count = 0; count < result.length; count++) {
    console.log(result[count]);
}

