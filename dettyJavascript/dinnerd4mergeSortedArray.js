function sortArray(numbers) {

    for (let count = 0; count < numbers.length; count++) {

        for (let next = count + 1; next < numbers.length; next++) {

            if (numbers[count] > numbers[next]) {

                let temp = numbers[count];

                numbers[count] = numbers[next];

                numbers[next] = temp;
            }
        }
    }
}


function mergeArrays(p, q) {

    let merged = new Array(p.length + q.length);

    let count = 0;
    let next = 0;

    for (let index = 0; index < merged.length; index++) {

        if (count < p.length && next < q.length) {

            if (p[count] < q[next]) {

                merged[index] = p[count];

                count++;

            } else {

                merged[index] = q[next];

                next++;
            }

        } else if (count < p.length) {

            merged[index] = p[count];

            count++;

        } else {

            merged[index] = q[next];

            next++;
        }
    }

    return merged;
}


function displayArray(numbers) {

    for (let count = 0; count < numbers.length; count++) {

        console.log(numbers[count]);
    }
}


function main() {

    let p = [16, 20, 12, 4, 8];

    let q = [28, 36, 32, 40, 24];

    sortArray(p);

    sortArray(q);

    console.log("First sorted array:");
    displayArray(p);

    console.log("Second sorted array:");
    displayArray(q);

    let result = mergeArrays(p, q);

    console.log("Merged sorted array:");
    displayArray(result);
}


main();
