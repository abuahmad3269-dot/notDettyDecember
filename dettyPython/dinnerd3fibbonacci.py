first = 0
second = 1

print("Fibonacci numbers up to 100:")

for count in range(100):

    if first > 100:
        break

    print(first, end=" ")

    next = first + second

    first = second
    second = next
