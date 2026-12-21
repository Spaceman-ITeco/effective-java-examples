package code.mu.java.tasker;

import java.util.Arrays;

// Дан массив с числами:
// int[] arr = {-1, 2, -3, 4, 5, 11};
//
// Найдите сумму тех элементов этого массива, которые больше нуля и меньше десяти.
public class Task57 {
    public static void main(String[] args){
        int[] arr = {-1, 2, -3, 4, 5, 11};
        int sum = 0;
        for (int i =0; i<arr.length; i++ )
            if (arr[i]>0 & arr[i]<10)
                sum = sum + arr[i];
        System.out.println(sum);
        sum = Arrays.stream(arr).filter(x->x>0&x<10).sum();
        System.out.println(sum);
    }
}
