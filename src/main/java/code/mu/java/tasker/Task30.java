package code.mu.java.tasker;

import java.util.stream.IntStream;

//Выведите в консоль все целые числа от 100 до 1.
public class Task30 {
    public static void main(String[] args){

        for (int i =100; i>=1; i--)
            System.out.print(i + " ");
        System.out.println();
        IntStream.rangeClosed(1, 100)
        .map(j -> 101 - j)
        .forEach(j -> System.out.print(j + " "));

        System.out.println();

        IntStream.iterate(100, ik-> ik >= 1, ik -> ik - 1)
                .forEach(ik -> System.out.print(ik + " "));


    }
}
