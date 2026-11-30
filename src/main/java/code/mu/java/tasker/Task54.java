package code.mu.java.tasker;

// Дан массив с числами:
// int[] arr = [1, 2, -3, 4, -5];
//
// Найдите сумму положительных элементов этого массива.

import java.util.Arrays;

public class Task54 {
    public static void main(String[] args){
        int[] arr = {1, 2, -3, 4, -5};
        int sum = 0;
        for (int i =0; i<arr.length; i++ )
            if (arr[i]>0)
                sum = sum + arr[i];
        System.out.println(sum);
        sum = Arrays.stream(arr).filter(x->x>0).sum();
        System.out.println(sum);
    }
}
