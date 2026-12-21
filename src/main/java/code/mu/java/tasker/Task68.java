package code.mu.java.tasker;

import java.util.Arrays;

// Дан массив с целыми числами:
// int[] {1, 2, 3, 4, 5};
//
// Поменяйте местами первый и второй элементы этого массива:
// int[] {2, 1, 3, 4, 5};
public class Task68 {
    public static void main(String[] args){
     int[] arr = {1, 2, 3, 4, 5};
        int tmp = arr[0];
        arr[0] = arr[1];
        arr[1] = tmp;
        System.out.print(Arrays.toString(arr));
    }
}
