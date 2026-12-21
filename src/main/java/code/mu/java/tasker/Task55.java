package code.mu.java.tasker;

// Дан массив с числами:
// int[] arr = {1, 2, 3, 4, 5};
//
// Выведите в консоль элементы этого массива в обратном порядке.

import java.util.Arrays;
import java.util.stream.IntStream;

public class Task55 {
    public static void main(String[] args){
        int[] arr = {1, 2, 3, 4, 6};
        for (int i = arr.length-1;i>=0; i--)
            System.out.print(arr[i] + " ");
        System.out.println();
      Arrays.stream(arr)
              .boxed()
              .sorted(java.util.Comparator.reverseOrder())
              .forEach(x -> System.out.print(x + " "));
        System.out.println();
        IntStream.rangeClosed(0,arr.length-1).map(j -> arr[arr.length-1-j])
                .forEach(jf -> System.out.print(jf + " "));

    }
}
