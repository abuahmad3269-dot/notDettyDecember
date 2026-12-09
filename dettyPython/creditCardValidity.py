# Method 1: Identify credit card type
def getCardType(number):

    if number.startswith("4"):

        return "Visa"

    elif number.startswith("5"):

        return "MasterCard"

    elif number.startswith("37"):

        return "American Express"

    elif number.startswith("6"):

        return "Discover"

    else:

        return "Unknown"


# Method 2: Check credit card length
def checkLength(number):

    return len(number) >= 13 and len(number) <= 16


# Method 3: Convert String into an integer array
def convertToArray(number):

    numbers = []

    for count in range(len(number)):

        numbers.append(int(number[count]))

    return numbers


# Method 4: Double every second digit from right to left
def doubleNumbers(numbers):

    for count in range(len(numbers) - 2, -1, -2):

        numbers[count] = numbers[count] * 2

        if numbers[count] >= 10:

            numbers[count] = numbers[count] // 10 + numbers[count] % 10


# Method 5: Calculate sum of all elements
def sumNumbers(numbers):

    total = 0

    for count in range(len(numbers)):

        total = total + numbers[count]

    return total


# Method 6: Check whether total is divisible by 10
def checkTotal(total):

    return total % 10 == 0


# Main program

number = input("Enter credit card number: ")

cardType = getCardType(number)

lengthValid = checkLength(number)

digitsOnly = number.isdigit()

valid = False

if lengthValid and digitsOnly and cardType != "Unknown":

    numbers = convertToArray(number)

    doubleNumbers(numbers)

    total = sumNumbers(numbers)

    valid = checkTotal(total)


print("\n----- CREDIT CARD DETAILS -----")

print("Credit card type:", cardType)

print("Credit card number:", number)

print("Credit card digit length:", len(number))

if valid:

    print("Credit card validity: Valid")

else:

    print("Credit card validity: Invalid")
