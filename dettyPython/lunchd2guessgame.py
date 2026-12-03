secret_number = 18
guess = 0
attempts = 0

print("===== GUESSING GAME =====")
print("Guess the secret number:")

while guess != secret_number:

    guess = int(input("Enter your guess: "))

    attempts += 1

    if guess < secret_number:
        print("Too low! Try again.")

    elif guess > secret_number:
        print("Too high! Try again.")

    else:
        print("Congratulations! You guessed correctly.")
        print("Secret number:", secret_number)
        print("Total attempts:", attempts)
