package code.mu.java.tasker;

import java.util.Random;
import java.util.stream.IntStream;

//Дан массив. Выведите в консоль каждый пятый его элемент.
public class Task100 {
    public static void main(String[] args){
        Random rnd = new Random();
        int[] arr = rnd.ints(101, -1500, 1500).toArray();
        for (int j=0; j<arr.length;j++)
            if(j%5==0) System.out.print(arr[j] + " ");
        System.out.println();
        IntStream.range(0, arr.length)
                .filter(j -> j % 5 == 0)
                .forEach(j -> System.out.print(arr[j] + " "));
        System.out.println();
        IntStream.range(0, (arr.length + 4) / 5)
                .map(i -> i * 5)           // 0, 5, 10, ...
                .forEach(j -> System.out.print(arr[j] + " "));
        System.out.println();
        IntStream.range(0, (arr.length + 4) / 5)
                .map(i -> i * 5)
                .filter(j -> j < arr.length)
                .forEach(j -> System.out.print(arr[j] + " "));
        System.out.println();
        IntStream.iterate(0, j -> j < arr.length, j -> j + 5)
                .forEach(j -> System.out.print(arr[j] + " "));
    }
}
