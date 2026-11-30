package code.mu.java.tasker;

import java.util.Arrays;
import java.util.OptionalDouble;

// Дан массив с целыми числами:
// int[] arr = {1, 2, 3, 4, 5};
//
// Найдите среднее арифметическое этого массива.
public class Task49 {
    public static void main(String[] args){

        int[] arr = {1, 2, 3, 4, 5};

        OptionalDouble avg = Arrays.stream(arr).average();
        System.out.println(avg);
    }
}
