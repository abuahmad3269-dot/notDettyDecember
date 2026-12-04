def split_words(word):

    words = word.split()

    return words


word = input("Enter a word or group of words: ")

result = split_words(word)

print("Words in the array:")

for count in range(len(result)):
    print(result[count])
