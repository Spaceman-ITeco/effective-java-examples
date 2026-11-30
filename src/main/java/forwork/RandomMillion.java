package forwork;

import java.util.Random;

public class RandomMillion {
    public static void main(String[] args) {
        int min = 100000;
        int max = 999999;
        Random rand = new Random();
        int numberDoc = rand.nextInt((max - min) + 1) + min;

        System.out.println(numberDoc);
    }
}
