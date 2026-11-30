package forwork;

import java.util.Random;

public class RandomSex {
    public static void main(String[] args){
        String sex = "Ж";
        Random random = new Random();
        if(random.nextInt(2)==0)
            sex = "Ж";
        else sex = "М";
        System.out.println(sex);


    }
}
