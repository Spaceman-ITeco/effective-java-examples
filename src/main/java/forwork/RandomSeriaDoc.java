package forwork;

import java.util.Random;

public class RandomSeriaDoc {
    public static void main(String[] args) {
        String seriaDoc="0000";
        Random rand = new Random();
        int max = 99;
        int min = 10;
        int firstPart = rand.nextInt((max - min) + 1) + min;
        int maxYear = 26;
        int minYear = 0;
        int secondPart = rand.nextInt((maxYear - minYear) + 1) + minYear;
        String secondPartString = String.valueOf(secondPart);
        if (secondPartString.length()==1)
            secondPartString = "0" + secondPartString;
        int maxYearOld = 99;
        int minYearOld = 97;
        int secondPartOld = rand.nextInt((maxYearOld - minYearOld) + 1) + minYearOld;
        int randomRand = rand.nextInt(9);
        if(randomRand>1)
            seriaDoc = String.valueOf(firstPart) + secondPartString;
        else
            seriaDoc = String.valueOf(firstPart) + String.valueOf(secondPartOld);

        System.out.println(seriaDoc);
    }
}
