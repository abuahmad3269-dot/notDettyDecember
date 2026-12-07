numbers = [0] * 100

sum = 0

for count in range(0, len(numbers)):

    numbers[count] = count + 1

    if numbers[count] % 5 == 0:

        sum = sum + numbers[count]

print("Sum =", sum)
