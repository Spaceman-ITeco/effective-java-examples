package code.mu.java.tasker;

import java.util.stream.IntStream;

//Выведите в консоль все числа кратные трем в промежутке от 1 до 100.
public class Task18 {
    public static void main(String[] args){
        int i;
        for (i=1;i<=100;i++)
            if(i%3==0)
                System.out.print(i + " ");
        System.out.println();
        IntStream.rangeClosed(1, 100)
                .filter(j -> j % 3 == 0)
                .forEach(j -> System.out.print(j + " "));
        System.out.println();
        IntStream.iterate(1, k -> k <= 100, k -> k + 1)
                .filter(k -> k % 3 == 0)
                .forEach(k -> System.out.print(k + " "));
    }
}
