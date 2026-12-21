package code.mu.java.tasker;

import java.util.Arrays;

// Дан массив с целыми числами:
// int[] {1, 2, 3, 4, 5};
//
// Поменяйте местами первый и последний элементы этого массива:
// int[] {5, 2, 3, 4, 1};
public class Task73 {
    public static void main(String[] args){
        int[] arr = {1, 2, 3, 4, 5};

        int temp = arr[0];
        arr[0] = arr[arr.length-1];
        arr[arr.length-1] = temp;
        System.out.println(Arrays.toString(arr));



    }
}
