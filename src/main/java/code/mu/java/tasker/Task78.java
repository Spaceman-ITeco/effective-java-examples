package code.mu.java.tasker;

import java.util.Arrays;

// Дан массив:
// int[] [1, 2, 3, 4, 5, 6]
//
// Получите из него следующий срез:
// int[] [1, 2, 3]
public class Task78 {
    public static void main(String[] args){

        int[] arr = {1, 2, 3, 4, 5, 6};
        int [] arr1 = Arrays.stream(arr).limit(3).toArray();
        System.out.println(Arrays.toString(arr1));
        int[] slice = Arrays.copyOf(arr, 3);

        System.out.println(Arrays.toString(slice));
    }
}
