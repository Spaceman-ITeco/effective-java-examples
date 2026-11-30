package code.mu.java.tasker;

import java.util.Arrays;
import java.util.stream.IntStream;

// Дан массив с целыми числами:
// int[] arr = {1, 2, 3, 4, 5};
//
// Найдите сумму элементов этого массива.
public class Task46 {
    public static void main(String[] args){

        int[] arr = {1, 2, 3, 4, 7};
        int sum = 0;
        for (int i = 0; i<arr.length;i++)
            sum = sum + arr[i];
        System.out.println(sum);

       sum = Arrays.stream(arr).sum();

        System.out.println(sum);
    }
}
