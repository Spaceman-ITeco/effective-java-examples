package code.mu.java.tasker;

// Дан массив со строками, содержащими целые числа:
// String[] {"123", "456", "789"};
//
// Преобразуйте этот массив так, чтобы значениями нового массива стали целые числа:
// int[] {123, 456, 789};

import java.util.Arrays;
import java.util.stream.IntStream;

public class Task56 {
    public static void main(String[] args){
        String[] arr = {"123", "456", "789"};
        int [] arrInt =new int[arr.length];
        for (int i = 0;i<arr.length;i++)
            arrInt[i] = Integer.parseInt(arr[i]);
        System.out.println(Arrays.toString(arrInt));

        int [] arrInt1 = IntStream
                .rangeClosed(0,arr.length-1)
                .map(j -> Integer.parseInt(arr[j]))
                .toArray();
        System.out.println(Arrays.toString(arrInt1));
    }
}
