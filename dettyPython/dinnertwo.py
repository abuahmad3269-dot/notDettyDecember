number = int(input("Enter Number of guests: "))

sapa_size = 4
small_size = 6
big_boys = 8
odogwu = 12

number_of_boxes = 0
remaining = 0
price = 0
print("--Enter Type of Pizza--")
print("1. Sapa Size")
print("2. Small Money")
print("3. Big Boys")
print("4. Odogwu")

choice = int(input("Enter your Choice: "))

match choice:   
    case 1:
        number_of_boxes = (number + sapa_size - 1) // sapa_size
        remaining = (number_of_boxes * sapa_size) - number
        price = number_of_boxes * 2500

    case 2:
        number_of_boxes = (number + small_size - 1) // small_size
        remaining = (number_of_boxes * small_size) - number
        price = number_of_boxes * 2900

    case 3:
        number_of_boxes = (number + big_boys - 1) // big_boys
        remaining = (number_of_boxes * big_boys) - number
        price = number_of_boxes * 4000

    case 4:
        number_of_boxes = (number + odogwu - 1) // odogwu
        remaining = (number_of_boxes * odogwu) - number
        price = number_of_boxes * 5200

    case _:
        print("Invalid input")

if 1 <= choice <= 4:
    print(f"\nThe Amount of boxes of pizza that should be bought is {number_of_boxes}")
    print(f"The remaining slices would be {remaining}")
    print(f"The total price is {price}")
