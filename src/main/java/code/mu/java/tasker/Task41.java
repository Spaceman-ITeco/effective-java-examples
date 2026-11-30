package code.mu.java.tasker;

import java.util.stream.IntStream;

// Дан массив со строками:
// String[] arr = {"ab", "cd", "ef"};
//
// Выведите в консоль первые символы элементов этого массива.
public class Task41 {
    public static void main(String[] args){
        String[] arr = {"ab", "cd", "ef"};
        for (int i = 0; i<arr.length; i++)
            System.out.print(arr[i].charAt(0) + " ");
        System.out.println();
        IntStream.range(0,arr.length).forEach(j ->System.out.print(arr[j].charAt(0)+" "));
    }
}
