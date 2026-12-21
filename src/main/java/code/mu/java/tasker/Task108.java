package code.mu.java.tasker;

// Даны целые числа, разделенные запятыми:
// String str = "12,34,56";
//
// Найдите сумму этих чисел.

import java.util.Arrays;

public class Task108 {
    public static void main(String[] args){
        String str = "12,34,56";
        int arrSum = Arrays.stream(Arrays.stream(str.split(","))
                .mapToInt(Integer::parseInt)
                .toArray()).sum();
        System.out.println(arrSum);
    }
}
