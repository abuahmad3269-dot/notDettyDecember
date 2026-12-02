def payment_calculator(user_input):
    normal_pay = 5000
    total_pay = 0

    if user_input < 0 or user_input > 100:
        print("Invalid Input")
    elif user_input >= 70:
        total_pay = (user_input * 500) + normal_pay
    elif user_input >= 60 and user_input <= 69:
        total_pay = (user_input * 250) + normal_pay
    elif user_input >= 50 and user_input <= 59:
        total_pay = (user_input * 200) + normal_pay
    elif user_input < 50:
        total_pay = (user_input * 160) + normal_pay

    return total_pay


user_input = int(input("How many packages were you able to deliver: "))
result = payment_calculator(user_input)
print("Your Total wage is", result)
