package code.mu.java.tasker;

// Дан массив с дробями:
// float[] arr = [1.456, 2.125, 3.32, 4.1, 5.34];
//
// Округлите эти дроби до одного знака в дробной части.

import java.util.Arrays;
import java.util.stream.IntStream;

public class Task107 {
    public static void main(String[] args){
        float[] arr = {1.456F, 2.125F, 3.32F, 4.1F, 5.34F};
        float[] arr1 = new  float[arr.length];
        for (int j=0; j<arr.length;j++)
            arr1[j] =  Math.round(arr[j] * 10) / 10.0F;
        System.out.println(Arrays.toString(arr1));
        Float[] boxed = IntStream.range(0, arr.length)
                .mapToObj(i -> Math.round(arr[i] * 10) / 10.0F)
                .toArray(Float[]::new);

        float[] arr2 = new float[boxed.length];
        for (int i = 0; i < boxed.length; i++) arr2[i] = boxed[i];

        System.out.println(Arrays.toString(arr2));
    }
}
