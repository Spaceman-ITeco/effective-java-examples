package forwork;

import java.util.Arrays;
import java.util.Random;

public class GeneratorSnils {

    public static void main(String[] args){
        Random rand = new Random();
        int minSNILS = 100000000;
        int maxSNILS = 999999999;
        long SNILS = rand.nextInt((maxSNILS - minSNILS)) + minSNILS;
        String snils9 = String.valueOf(SNILS);
        int[] snilsArray = Arrays.stream(snils9.split("")).mapToInt(Integer::parseInt).toArray();
        int sum = 0;
        for (int i =0; i<snilsArray.length;i++)
        { sum = sum + snilsArray[i]*(9-i);}
        if(sum==100) {
            sum = 0;
        }
        else if (sum >= 101) {
            sum = sum % 101;
        }
        String snils2 = String.valueOf(sum);
        if (snils2.length()==1)
        {snils2 = "0"+snils2;}

        long fullSnils = Long.parseLong(snils9 + snils2);

        System.out.println(fullSnils);

    }
}
