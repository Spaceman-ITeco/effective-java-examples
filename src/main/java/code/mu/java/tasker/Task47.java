package code.mu.java.tasker;

// Дано некоторое целое число:
// int num = 12345;
//
// Выведите в консоль все его цифры с конца.

import java.util.stream.IntStream;

public class Task47 {
    public static void main(String[] args){

        int num = 12345;

        String s = String.valueOf(num);
        for (int i = s.length()-1; i>=0; i-- )
         System.out.print(s.charAt(i) + " ");
        System.out.println();
        IntStream.rangeClosed(0,s.length()-1).map(j -> s.length()-1 - j)
                .forEach(j -> System.out.print(s.charAt(j) + " "));

    }
}
