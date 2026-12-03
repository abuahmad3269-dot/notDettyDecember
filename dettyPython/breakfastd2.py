def love(floweronepetals, flowertwopetals):
    if (floweronepetals % 2) != (flowertwopetals % 2):
        return "true"
    else:
        return "false"

print(love(2, 6))

