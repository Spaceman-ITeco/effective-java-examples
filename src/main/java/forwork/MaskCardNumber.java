package forwork;

import java.util.Random;

public class MaskCardNumber {
    public static void main(String[] args) {
        Random rand = new Random();
        String maskCardNumber ="******";
        int maxFirstPart = 999999;
        int minFirstPart = 100000;
        int firstPart = rand.nextInt((maxFirstPart - minFirstPart) + 1) + minFirstPart;
        int maxSecondPart = 9999;
        int minSecondPart = 1000;
        int secondPart = rand.nextInt((maxSecondPart - minSecondPart) + 1) + minSecondPart;

        maskCardNumber = String.valueOf(firstPart) + maskCardNumber + String.valueOf(secondPart);

        System.out.println(maskCardNumber);

    }
}
