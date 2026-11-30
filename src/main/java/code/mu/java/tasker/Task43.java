package code.mu.java.tasker;

import java.util.stream.LongStream;

// Дано некоторое целое число:
// byte num = 12;
//
// Найдите факториал этого числа.
public class Task43 {
    public static void main(String[] args){
        byte num = 12;
        long fact = 1;
        for (int i = 1; i<=num; i++)
            fact = fact * i;
        System.out.print(fact);
        System.out.println();
        long factorial = LongStream.rangeClosed(1, num)
                .reduce(1L, (a, b) -> a * b);
        System.out.print(factorial);
        System.out.println();


    }
}
