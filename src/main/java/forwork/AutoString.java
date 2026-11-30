package forwork;

import java.util.Random;

public class AutoString {
    public static void main(String[] args){
        String randomString = usingRandomString();
        System.out.println("Random string is: " + randomString);
    }
    static String usingRandomString() {
        Random random = new Random();
        String alphabetsInLowerCase = "абвгдеёжзийклмнопрстуфхцчшщъыьэюя";

        // initialize a string to hold result
        StringBuffer randomString = new StringBuffer();
        // loop for 10 times
        for (int i = 0; i < 4; i++) {
            // generate a random number between 0 and length of all characters
            int randomIndex = random.nextInt(alphabetsInLowerCase.length());
            // retrieve character at index and add it to result
            randomString.append(alphabetsInLowerCase.charAt(randomIndex));
        }
        return "Авто" + randomString.toString();
    }

}
