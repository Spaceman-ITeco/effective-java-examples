package code.mu.java.tasker;

import java.util.Arrays;

// Через запятую написаны целые числа:
// String str = "1,2,10,100,3";
//
// Получите максимальное из этих чисел.
public class Task112 {
    public static void main(String[] args){
        String str = "1,2,10,100,3";
        int max = Arrays.stream(str.split(","))
                .mapToInt(Integer::parseInt).max()
                .orElse(0);
        System.out.println(max);
    }
}
