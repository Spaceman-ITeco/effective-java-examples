package code.mu.java.tasker;

import java.util.Arrays;
import java.util.stream.IntStream;
import java.util.stream.Stream;

// Даны два массива:
// int[] arr1 = [1, 2, 3];
// int[] arr2 = [4, 5, 6];
//
// Объедините эти массивы в один:
// int[] {1, 2, 3, 4, 5, 6}
public class Task93 {
    public static void main(String[] args){
        int[] arr1 = {1, 2, 3};
        int[] arr2 = {4, 5, 7};
        int[] arr3 = new int [arr1.length +arr2.length];
        for (int i =0;i<arr1.length;i++)
            arr3[i] = arr1[i];
        for (int i =0;i<arr2.length;i++)
            arr3[i+arr1.length] = arr2[i];
        System.out.println(Arrays.toString(arr3));

        int[] merged = IntStream.concat(Arrays.stream(arr1), Arrays.stream(arr2))
                .toArray();

        System.out.println(Arrays.toString(merged));

        int[] merged1 = Stream.of(arr1,arr2)
                .flatMapToInt(Arrays::stream)
                .toArray();

        System.out.println(Arrays.toString(merged1));

        int[] m6 = new int[arr1.length + arr2.length];
        System.arraycopy(arr1, 0, m6, 0, arr1.length);
        System.arraycopy(arr2, 0, m6, arr1.length, arr2.length);
        System.out.println("arraycopy:    " + Arrays.toString(m6));
    }
}
