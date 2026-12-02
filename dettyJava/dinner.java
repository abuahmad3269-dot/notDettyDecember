public class BackToSenderLogistics {

    public static int disperchersWages(int numberOfDeliveries) {
        int normalPay = 5000;
        int totalPay = 0;

        if (numberOfDeliveries < 50) {
            totalPay = (numberOfDeliveries * 160) + normalPay;
        }
        else if (numberOfDeliveries >= 50 && numberOfDeliveries < 60) {
            totalPay = (numberOfDeliveries * 200) + normalPay;
        }
        else if (numberOfDeliveries >= 60 && numberOfDeliveries < 70) {
            totalPay = (numberOfDeliveries * 250) + normalPay;
        }
        else if (numberOfDeliveries >= 70) {
            totalPay = (numberOfDeliveries * 500) + normalPay;
        }

        return totalPay;
    }

    public static void main(String[] args) {

        int deliveryNumber = 80;
        int result = disperchersWages(deliveryNumber);

        System.out.println("The rider's total pay is " + result);
    }
}
