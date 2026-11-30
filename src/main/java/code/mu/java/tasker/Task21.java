package code.mu.java.tasker;

import java.util.stream.IntStream;

//Найдите сумму всех целых чисел от 1 до 100.
public class Task21 {
    public static void main(String[] args){

        int i;
        int sum = 0;
        for (i=1;i<=100;i++)
            sum = sum + i;
        System.out.println(sum);
        sum = IntStream.rangeClosed(1, 100).sum();
        System.out.println(sum);


    }
}
