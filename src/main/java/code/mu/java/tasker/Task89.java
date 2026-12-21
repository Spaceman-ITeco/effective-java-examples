package code.mu.java.tasker;

import java.util.Arrays;
import java.util.stream.IntStream;
import java.util.stream.Stream;

// Дан массив с дробными числами:
// float[] arr = {1.11, 2.23, 3.45, 4.66, 5.98};
//
// Округлите элементы этого массива до целой части и запишите в новый массив.
public class Task89 {
    public static void main(String[] args){
        float[] arr = {1.11F, 2.23F, 3.45F, 4.66F, 6.98F};
        int [] arr1 = new int[arr.length];
        for (int i =0; i<arr.length;i++)
            arr1[i] = (int) arr[i];
        System.out.println(Arrays.toString(arr1));
        int[] arr2 = IntStream.range(0, arr.length)
                .map(i -> (int) arr[i])
                .toArray();
// [1, 2, 3, 4, 6]

        System.out.println(Arrays.toString(arr2));
// [1, 2, 3, 4, 6]
        int[] rounded = IntStream.range(0, arr.length)
                .map(i -> Math.round(arr[i]))
                .toArray();
// [1, 2, 3, 5, 7]
        System.out.println(Arrays.toString(rounded ));

    }
}
