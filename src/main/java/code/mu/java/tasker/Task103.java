package code.mu.java.tasker;

// Даны три массива:
// int[] arr1 = [1, 2, 3];
// int[] arr2 = [4, 5, 6];
// int[] arr3 = [7, 8, 9];
//
// Объедините эти массивы в один:
// int[] {1, 2, 3, 4, 5, 6, 7, 8, 9}

import java.util.Arrays;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class Task103 {
    public static void main(String[] args){
        int[] arr1 = {1, 2, 3};
        int[] arr2 = {4, 5, 6};
        int[] arr3 = {7, 8, 9};
        int[] merged = IntStream.concat(Arrays.stream(arr1), Arrays.stream(arr2))
                .toArray();
        merged = IntStream.concat(Arrays.stream(merged), Arrays.stream(arr3))
                .toArray();

        System.out.println(Arrays.toString(merged));

        int[] merged1 = Stream.of(arr1,arr2,arr3)
                .flatMapToInt(Arrays::stream)
                .toArray();

        System.out.println(Arrays.toString(merged1));

        int[] m6 = new int[arr1.length + arr2.length+ arr3.length];
        System.arraycopy(arr1, 0, m6, 0, arr1.length);
        System.arraycopy(arr2, 0, m6, arr1.length, arr2.length);
        System.arraycopy(arr3, 0, m6, arr1.length + arr2.length, arr3.length);
        System.out.println("arraycopy:    " + Arrays.toString(m6));
        merged = merge(arr1, arr2, arr3);
        System.out.println(Arrays.toString(merged));
    }
    public static int[] merge(int[]... arrays) {
        int total = 0;
        for (int[] arr : arrays) total += arr.length;

        int[] result = new int[total];
        int pos = 0;
        for (int[] arr : arrays) {
            System.arraycopy(arr, 0, result, pos, arr.length);
            pos += arr.length;
        }
        return result;
    }
}
