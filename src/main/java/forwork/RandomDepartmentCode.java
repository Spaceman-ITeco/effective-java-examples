package forwork;

import java.util.Random;

public class RandomDepartmentCode {
    public static void main(String[] args) {
    String departmentCode = "000-000";
        Random rand = new Random();
        int max = 99;
        int min = 0;
        int maxEnd = 3;
        int firstPartBegin = rand.nextInt(max+1);
        String firstPartBeginString = String.valueOf(firstPartBegin);
         if (firstPartBeginString.length()==1)
             firstPartBeginString = "0" + firstPartBeginString;
         int firstPartEnd = rand.nextInt(maxEnd+1);
        int secondPartBegin = rand.nextInt(max+1);
        String secondPartBeginString = String.valueOf(secondPartBegin);
        if (secondPartBeginString.length()==1)
            secondPartBeginString = "0" + secondPartBeginString;
        int secondPartEnd = rand.nextInt(maxEnd+1);
        departmentCode = firstPartBeginString + String.valueOf(firstPartEnd)
                + "-"+secondPartBeginString + String.valueOf(secondPartEnd);
        System.out.println(departmentCode);
    }
}
