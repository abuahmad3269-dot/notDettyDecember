numbers = [0] * 15
count = 0

print("Enter numbers from 1 to 15.")
print("Enter 22 to stop.")

number = int(input("Enter a number: "))

while number != 22 and count < len(numbers):

    if 1 <= number <= 15:
        numbers[count] = number
        count += 1
    else:
        print("Invalid number!")

    if count < len(numbers):
        number = int(input("Enter another number: "))

print("\nStar output:")

for row in range(count):
    for column in range(1, numbers[row] + 1):
        print("*", end="")
    print()

