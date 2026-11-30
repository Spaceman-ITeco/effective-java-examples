package code.mu.java.tasker;

import java.util.Arrays;
import java.util.stream.IntStream;

// Дан массив:
// int[10] arr;
//
// С помощью цикла заполните этот массив целыми числами от 1 до 10.
public class Task50 {
    public static void main(String[] args){

        int[] arr = new int[10];
        for (int i =0; i<10; i++)
        {     arr[i] = i+1;
        System.out.print(arr[i] + " ");}

        System.out.println();
        int[] arr2 = IntStream.rangeClosed(1, 10).toArray();
        Arrays.stream(arr2).forEach(j -> System.out.print(arr2[j-1] + " "));



    }
}
