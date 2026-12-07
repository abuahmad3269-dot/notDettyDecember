function love(floweronepetals, flowertwopetals) {
  if ((floweronepetals % 2) !== (flowertwopetals % 2)) {
    return "true";
  } else {
    return "false";
  }
}

console.log(love(4, 1));


