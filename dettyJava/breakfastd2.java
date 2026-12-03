public class PetalsOfFlower {
    public static String love(int floweronepetals, int flowertwopetals) {
        if ((floweronepetals % 2) != (flowertwopetals % 2)) {
            return "true";
        } else {
            return "false";
        }
    }

    public static void main(String[] args) {
        System.out.println(love(4, 3));
    }
}

