package code.mu.java.tasker;

import java.util.Arrays;

//Найдите среднее арифметическое всех целых чисел от 1 до 100.
public class Task44 {
    public static void main(String[] args){

        int arr [] = new int[100];
        for (int i = 1; i<=100;i++)
            arr[i-1] = i;
        int sum = 0;
        for (int x : arr) sum += x;

        double avg = (double) sum / arr.length;

        System.out.println(avg);
        avg = Arrays.stream(arr)
                .average()
                .orElse(0);

        System.out.println(avg);

    }
}
