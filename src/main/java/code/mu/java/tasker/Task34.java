package code.mu.java.tasker;

import java.util.stream.IntStream;

//Выведите в консоль все целые числа от -100 до 0.
public class Task34 {
    public static void main(String[] args){

        for (int i=-100;i<=0;i++)
            System.out.print(i + " ");
        System.out.println();
        IntStream.iterate(-100, ik-> ik <= 0, ik -> ik + 1)
                .forEach(ik -> System.out.print(ik + " "));
        System.out.println();
        IntStream.rangeClosed(-101, -1)
                .map(j -> j +1)
                .forEach(j -> System.out.print(j + " "));

    }
}
