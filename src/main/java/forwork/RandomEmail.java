package forwork;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Random;

public class RandomEmail {
    public static void main(String[] args){
        String randomString = usingRandomLatinString() + "@"+usingLatinAndDigitals()+".ru";
        System.out.println("Random string is: " + randomString);

    }
    public static String usingRandomLatinString()  {
        Random random = new Random();
        String alphabetsInLowerCase = "abcdefghijklmnopqrstuvwxyz";
        SimpleDateFormat sdfDate = new SimpleDateFormat("yyyy-MM-dd");//dd/MM/yyyy
        Date now = new Date();
        Calendar cal = GregorianCalendar.getInstance();
        cal.setTime(now);
        sdfDate.format(cal.getTime());
        String strDate = sdfDate.format(cal.getTime());
        // initialize a string to hold result
        StringBuffer randomString = new StringBuffer();
        // loop for i times
        for (int i = 0; i < 6; i++) {
            // generate a random number between 0 and length of all characters
            int randomIndex = random.nextInt(alphabetsInLowerCase.length());
            // retrieve character at index and add it to result
            randomString.append(alphabetsInLowerCase.charAt(randomIndex));
        }
        return randomString + strDate;
    }

    public static String usingLatinAndDigitals()
    {
        Random random = new Random();
        String alphabetsInLowerCase = "abcdefghijklmnopqrstuvwxyz";
        int d = (int) (Math.random() * 10);
    StringBuilder randomString = new StringBuilder();
        // loop for i times
        for (int i = 0; i < 6; i++) {
            // generate a random number between 0 and length of all characters
            int randomIndex = random.nextInt(alphabetsInLowerCase.length());
            // retrieve character at index and add it to result
            randomString.append(alphabetsInLowerCase.charAt(randomIndex));
        }

        return randomString.toString() +d;
    }
}
