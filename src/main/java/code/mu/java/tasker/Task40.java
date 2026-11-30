package code.mu.java.tasker;

import java.util.stream.IntStream;

// Дан массив с целыми числами:
// int[] arr = {1, 2, 3, 4, 5};
//
// Выведите в консоль элементы этого массива.
public class Task40 {
    public static void main(String[] args){

        int[] arr = {1, 2, 3, 4, 5};
        for (int i = 0; i<arr.length;i++)
            System.out.print(arr[i] + " ");
        System.out.println();
        IntStream.range(0,arr.length).forEach(j ->System.out.print(arr[j]+" "));
    }
}
