package code.mu.java.tasker;

import java.util.Arrays;

// Дан массив с целыми числами:
// int[] arr = {1, 2, 3, 4, 5};
//
// Найдите сумму квадратов элементов этого массива.
public class Task60 {
    public static void main(String[] args){
        int[] arr = {1, 2, 3, 8, 5};
        int sum = 0;

        for (int i =0; i<arr.length; i++)
            sum = (int) (sum + Math.pow(arr[i],2));
        System.out.println("Array: " + sum);

        int sum1 = Arrays.
                stream(arr)
                .map(x -> x*x)
                .sum();
        System.out.println("Stream: " + sum1);
    }
}
