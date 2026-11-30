package code.mu.java.tasker;

//Найдите сумму всех целых нечетных чисел в промежутке от 1 до 100.

import java.util.stream.IntStream;

public class Task24 {
    public static void main(String[] args){
        int i;
        int sum = 0;
        for (i=1;i<=100;i++)
            if(i%2!=0)
            sum = sum + i;
        System.out.println(sum);
        sum = IntStream.rangeClosed(1, 100).filter(j -> j % 2 != 0).sum();
        System.out.println(sum);

    }
}
