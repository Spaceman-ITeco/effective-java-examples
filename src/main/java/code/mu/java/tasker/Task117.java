package code.mu.java.tasker;

// Даны два массива:
// int[] arr1 = {1, 2, 3};
// int[] arr2 = {4, 5, 6};
//
// Переберите эти массивы одним циклом и в каждой итерации выводите их элементы следующим образом:
// "1,4"
// "2,5"
// "3,6"

import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class Task117 {
    public static void main(String[] args){
        int[] arr1 = {1, 2, 3};
        int[] arr2 = {4, 5, 6};
    for (int i = 0; i < arr1.length; i++) System.out.println("\"" + arr1[i] + "," + arr2[i] +"\"" );
        IntStream.range(0, arr1.length)
                .forEach(i -> System.out.println("\"" + arr1[i] + "," + arr2[i] + "\""));
        int n = Math.min(arr1.length, arr2.length);

        IntStream.range(0, n)
                .forEach(i -> System.out.println("\"" + arr1[i] + "," + arr2[i] + "\""));
        String result = IntStream.range(0, arr1.length)
                .mapToObj(i -> "\"" + arr1[i] + "," + arr2[i] + "\"")
                .collect(Collectors.joining("\n"));

        System.out.println(result);
        IntStream.range(0, arr1.length)
                .forEach(i -> System.out.printf("\"%d,%d\"%n", arr1[i], arr2[i]));
    }
}
