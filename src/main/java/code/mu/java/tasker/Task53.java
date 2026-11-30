package code.mu.java.tasker;

import java.util.Arrays;
import java.util.stream.IntStream;

// Дан массив:
// int[10] arr;
//
// С помощью цикла заполните этот массив целыми числами от 10 до 1.
public class Task53 {
    public static void main(String[] args){
        int[] arr = new int[10];
        for (int i =10; i>0; i--)
        {     arr[i-1] = i;
            System.out.print(arr[i-1] + " ");}
        System.out.println();
        int[] arr2 = IntStream.rangeClosed(1, 10)
                .map(x ->11 - x)
                .toArray();
        System.out.println(Arrays.toString(arr2));
        arr = IntStream.iterate(10, i -> i >= 1, i -> i - 1)
                .toArray();

        System.out.println(Arrays.toString(arr));
    }
}
