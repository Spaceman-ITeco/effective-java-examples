package code.mu.java.tasker;

// Дан массив с числами:
// int[] arr = {1, 2, 3, 4, 5};
//
// Слейте элементы этого массива в строку:
// "12345"

import java.util.Arrays;
import java.util.stream.Collectors;

public class Task61 {
    public static void main(String[] args){
        int[] arr = {3, 2, 3, 4, 5};
        String string ="";
        for (int i = 0; i<arr.length;i++)
            string = string + arr[i];
        System.out.println(string);
    String string1 = Arrays.stream(arr).mapToObj(String::valueOf).collect(Collectors.joining(""));
        System.out.println(string1);
    }
}
