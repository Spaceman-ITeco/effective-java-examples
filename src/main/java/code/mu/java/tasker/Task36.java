package code.mu.java.tasker;

import java.util.stream.IntStream;

//Найдите сумму всех целых четных чисел в промежутке от 1 до 100.
public class Task36 {
    public static void main(String[] args){
        int i;
        int sum = 0;
        for (i=1;i<=100;i++)
            if(i%2==0)
                sum = sum + i;
        System.out.println(sum);
        sum = IntStream.rangeClosed(1, 100).filter(j -> j % 2 == 0).sum();
        System.out.println(sum);
    }
}
