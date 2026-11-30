package forwork;

import java.util.Random;

public class DigitalPhones {
    public static void main(String[] args){
        long phone1 = (long) (Math.random() * (5999999999L+1)) + 1000000000L;

        String phoneString= String.valueOf(phone1);
        if(phoneString.length()==9)
        {phoneString = phoneString + "1";}
        System.out.println(phoneString);
    }
}
