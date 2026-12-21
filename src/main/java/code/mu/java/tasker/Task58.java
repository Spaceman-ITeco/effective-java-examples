package code.mu.java.tasker;

import java.util.Arrays;
import java.util.stream.IntStream;

// Дан массив с целыми числами:
// int[] arr = {1, 2, 3, 4, 5};
//
// Выведите в консоль элементы этого массива, которые являются четными числами.
public class Task58 {
    public static void main(String[] args){
        int[] arr = {1, 8, 3, 14, 16};
        for (int i=0;i<arr.length;i++)
            if(arr[i]%2==0)
                System.out.print(arr[i] + " ");
        System.out.println();
        IntStream.rangeClosed(0, arr.length-1)
                .map(x ->arr[x])
                .filter(j ->j%2==0)
                .forEach(k ->System.out.print(k + " "));
        System.out.println();
        Arrays.stream(arr)
                .filter(x -> x%2 == 0)
                .forEach( j ->System.out.print(j + " "));



    }
}
