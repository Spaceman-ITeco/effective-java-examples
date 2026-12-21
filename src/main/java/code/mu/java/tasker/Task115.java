package code.mu.java.tasker;

import java.util.Arrays;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

// Дан некоторый массив, например, вот такой:
// int arr = {1, 2, 3, 4, 5, 6};
//
// Поделите сумму первой половины элементов этого массива на сумму второй половины элементов.
public class Task115 {
    public static void main(String[] args){
        int [] arr = new int[]{1, 2, 3, 4, 5, 6};
        int sum1 = Arrays.stream(arr)
                .limit(arr.length/2).sum();
        System.out.println(sum1);
        int sum2 = Arrays.stream(arr)
                .skip(arr.length/2)
                .limit(arr.length/2).sum();
        System.out.println(sum2);
        System.out.println((double)sum1/sum2);
        int h = arr.length / 2;

        sum1 = Arrays.stream(arr, 0, h).sum();
        sum2 = Arrays.stream(arr, h, 2 * h).sum();

        System.out.printf("%d%n%d%n%.4f%n", sum1, sum2, (double) sum1 / sum2);
        int[] sums = IntStream.range(0, arr.length)
                .boxed()
                .collect(Collectors.teeing(
                        Collectors.filtering(i -> i < h, Collectors.summingInt(i -> arr[i])),
                        Collectors.filtering(i -> i >= h && i < 2 * h, Collectors.summingInt(i -> arr[i])),
                        (a, b) -> new int[]{a, b}
                ));

        System.out.printf("%d%n%d%n%.4f%n", sums[0], sums[1], (double) sums[0] / sums[1]);
    }
}
