package code.mu.java.tasker;

import java.util.Arrays;
import java.util.Set;
import java.util.stream.Collectors;

// Даны два массива:
// int[] arr1 = [1, 2, 3, 4, 5];
// int[] arr2 = [4, 5, 6, 7, 8];
//
// Выведите в консоль общие элементы этих массивов:
// 4
// 5
public class Task97 {
    public static void main(String[] args){
        int[] arr1 = {1, 2, 3, 4, 5,11,0};
        int[] arr2 = {11,4, 5, 6, 7, 8,9};
        for (int k : arr1)
            for (int i : arr2)
                if (k == i)
                    System.out.println(i);
        Arrays.stream(arr1)
                .filter(k -> Arrays.stream(arr2).anyMatch(i -> i == k))
                .forEach(System.out::println);
        Set<Integer> set2 = Arrays.stream(arr2).boxed().collect(Collectors.toSet());

        Arrays.stream(arr1)
                .filter(set2::contains)
                .forEach(System.out::println);
        Arrays.stream(arr1)
                .filter(set2::contains)
                .distinct()
                .forEach(System.out::println);
        int[] common = Arrays.stream(arr1)
                .filter(set2::contains)
                .distinct()
                .toArray();

        System.out.println(Arrays.toString(common));   // [4, 5, 11]
        Set<Integer> s1 = Arrays.stream(arr1).boxed().collect(Collectors.toSet());
        Set<Integer> s2 = Arrays.stream(arr2).boxed().collect(Collectors.toSet());

        s1.retainAll(s2);   // s1 теперь содержит только общие

        System.out.println(s1);   // [4, 5, 11]
    }
}
