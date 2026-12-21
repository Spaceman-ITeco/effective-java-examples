package code.mu.java.tasker;

import java.util.Arrays;
import java.util.List;

// Дан массив:
// int[] {1, 2, 3, 4, 5, 6}
//
// Получите из него два последних элемента:
// int[] {5, 6}
public class Task88 {
    public static void main(String[] args){

        int[] arr = {1, 2, 3, 4, 5, 6};
        int [] arr1 = Arrays.stream(arr).skip(4).toArray();
        System.out.println(Arrays.toString(arr1));
        int[] slice = Arrays.copyOfRange(arr, 4,6);
        int[] lastTwo = new int[2];
        System.arraycopy(arr, arr.length - 2, lastTwo, 0, 2);
        System.out.println(Arrays.toString(lastTwo));   // [5, 6]
        System.out.println(Arrays.toString(slice));
        int[] arr3 = Arrays.stream(arr, 4, 6).toArray();
        System.out.println(Arrays.toString(arr3));
        List<Integer> list = Arrays.stream(arr).boxed().toList();
        List<Integer> sub = list.subList(4, 6);

        int[] arr4 = sub.stream().mapToInt(Integer::intValue).toArray();
        System.out.println(Arrays.toString(arr4));
        System.out.println(Arrays.toString(lastN(arr, 2)));
    }
    public static int[] lastN(int[] arr, int n) {
        if (arr == null || n <= 0) return new int[0];
        int count = Math.min(n, arr.length);
        int[] result = new int[count];
        System.arraycopy(arr, arr.length - count, result, 0, count);
        return result;
    }
}
