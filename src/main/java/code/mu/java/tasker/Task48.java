package code.mu.java.tasker;

import java.util.Arrays;

// Дан массив с целыми числами:
// int[] arr = {1, 2, 3, 4, 5};
//
// Найдите сумму квадратов элементов этого массива.
public class Task48 {
    public static void main(String[] args){

        int[] arr = {1, 2, 3, 4, 5};
        double sum = 0;
        for (int i =0; i<arr.length;i++)
            sum = sum + Math.pow(arr[i],2);
        System.out.println(sum);

        int sumSquares = Arrays.stream(arr)
                .map(x -> x * x)
                .sum();

        System.out.println(sumSquares);

    }
}
