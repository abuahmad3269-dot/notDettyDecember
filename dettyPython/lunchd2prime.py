number = int(input("Enter a number: "))

count = 0

for numberToCheck in range(1, number + 1):

    if number % numberToCheck == 0:
        count += 1

if count == 2:
    print(number, "is a prime number.")
else:
    print(number, "is not a prime number.")



print("Prime numbers between 1 and", number, ":")

for numberToCheck in range(2, number + 1):

    factor = 0

    for factorNumber in range(1, numberToCheck + 1):

        if numberToCheck % factorNumber == 0:
            factor += 1

    if factor == 2:
        print(numberToCheck, end=" ")
