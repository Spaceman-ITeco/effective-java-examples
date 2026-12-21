package code.mu.java.tasker;

import java.util.Arrays;
import java.util.List;

// Дан массив:
// int[] [1, 2, 3, 4, 5, 6]
//
// Получите из него следующий срез:
// int[] [3, 4, 5]
public class Task84 {
    public static void main(String[] args){
        int[] arr = {1, 2, 3, 4, 5, 6};
        int [] arr1 = Arrays.stream(arr).skip(1).limit(3).toArray();
        System.out.println(Arrays.toString(arr1));
        int[] slice = Arrays.copyOfRange(arr, 1,4);

        System.out.println(Arrays.toString(slice));
        int[] arr2 = new int[3];
        System.arraycopy(arr, 1, arr2, 0, 3);
        System.out.println(Arrays.toString(arr2));
        int[] arr3 = Arrays.stream(arr, 1, 4).toArray();
        System.out.println(Arrays.toString(arr3));
        List<Integer> list = Arrays.stream(arr).boxed().toList();
        List<Integer> sub = list.subList(1, 4);

        int[] arr4 = sub.stream().mapToInt(Integer::intValue).toArray();
        System.out.println(Arrays.toString(arr4));
    }
}
