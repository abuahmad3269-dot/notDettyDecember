def sortArray(numbers):

    for count in range(len(numbers)):

        for next in range(count + 1, len(numbers)):

            if numbers[count] > numbers[next]:

                temp = numbers[count]

                numbers[count] = numbers[next]

                numbers[next] = temp


def mergeArrays(p, q):

    merged = [0] * (len(p) + len(q))

    count = 0
    next = 0

    for index in range(len(merged)):

        if count < len(p) and next < len(q):

            if p[count] < q[next]:

                merged[index] = p[count]

                count += 1

            else:

                merged[index] = q[next]

                next += 1

        elif count < len(p):

            merged[index] = p[count]

            count += 1

        else:

            merged[index] = q[next]

            next += 1

    return merged


def displayArray(numbers):

    for count in range(len(numbers)):

        print(numbers[count], end=" ")

    print()


def main():

    p = [16, 20, 12, 4, 8]

    q = [28, 36, 32, 40, 24]

    sortArray(p)

    sortArray(q)

    print("First sorted array:")
    displayArray(p)

    print("Second sorted array:")
    displayArray(q)

    result = mergeArrays(p, q)

    print("Merged sorted array:")
    displayArray(result)


main()
