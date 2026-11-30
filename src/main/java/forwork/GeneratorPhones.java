package forwork;

import java.util.Random;

public class GeneratorPhones {
    public static void main(String[] args){
        Random rand = new Random();
        int three = rand.nextInt(899) + 100;
        int two = rand.nextInt(89) + 10;
        String phone = "+7(" + three +")"+three+"-"+two+"-"+two;
        System.out.println(phone);
    }
}
