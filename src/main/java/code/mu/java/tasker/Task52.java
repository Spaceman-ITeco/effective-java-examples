package code.mu.java.tasker;

// Дан массив с числами:
// int[] {1, 2, 3, 4};
//
// Увеличьте каждый элемент этого массива в два раза:
// int[] {2, 4, 9, 8};

import java.util.Arrays;

public class Task52 {
    public static void main(String[] args){

        int[] arr = {1, 2, 3, 4};
        for (int i = 0; i<arr.length; i++)
        {arr[i] = arr[i]*2;
        System.out.print(arr[i] + " ");}
        System.out.println();
        int[] arr2 = {1, 2, 3, 10};
        Arrays.stream(arr2)
                .map(x -> x * 2)
                .forEach(x -> System.out.print(x + " "));
    }

}
