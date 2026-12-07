def find_index(numbers, value):

    for count in range(len(numbers)):

        if numbers[count] == value:

            return count

    return -1


numbers = [10, 20, 30, 40, 50]

value = 30

result = find_index(numbers, value)

print("Index =", result)
