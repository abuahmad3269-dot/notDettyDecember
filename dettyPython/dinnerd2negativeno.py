def count_negative(numbers):

    count = 0

    for number in numbers:

        if number < 0:
            count += 1

    return count

numbers = []

for number in range(5):
    value = int(input("Enter a number: "))
    numbers.append(value)

result = count_negative(numbers)

print("Number of negative numbers:", result)
