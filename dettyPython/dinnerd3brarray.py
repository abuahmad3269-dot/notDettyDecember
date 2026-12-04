def reverse_array(numbers):

    for start in range(len(numbers) // 2):

        end = len(numbers) - 1 - start

        temp = numbers[start]

        numbers[start] = numbers[end]

        numbers[end] = temp


numbers = [10, 20, 30, 40, 50]

reverse_array(numbers)

print(numbers)
