package code.mu.java.tasker;

import java.util.stream.IntStream;

// Дано некоторое целое число:
// int num = 12;
//
// Выведите в консоль все делители этого числа.
public class Task38 {public static void main(String[] args)
{
    int n = 12;

    for (int i = 1; i <= n; i++) {
        if (n % i == 0) {
            System.out.print(i + " ");
        }
    }
    System.out.println();
    IntStream.rangeClosed(1, n)
            .filter(i -> n % i == 0)
            .forEach(i -> System.out.print(i + " "));

}
}
