package code.mu.java.tasker;

import java.util.Arrays;

// Дан массив с числами
// int[] arr = [1, -2, -3, 4, -5, 6];
//
// Подсчитайте количество отрицательных чисел в этом массиве.
public class Task90 {
    public static void main(String[] args){
        int[] arr = {1, -2, -3, 4, -7, 6,0,-17};
        int count = 0;
        for (int j : arr)
            if (j < 0)
                count += 1;
        System.out.println(count);
         int count1 = (int) Arrays.stream(arr).filter(x ->x<0).count();
         System.out.println(count1);
    }
}
