package code.mu.java.tasker;

import java.util.stream.IntStream;

import static org.apache.commons.lang3.BooleanUtils.forEach;

// Дано некоторое число:
// 12345
//
// Найдите сумму цифр этого числа.
public class Task28 {
    public static void main(String[] args){

        int a = 12347;
        String str = Integer.toString(a);
        int sum = 0;

        int i;
        for (i = str.length()-1; i>=0;i--)
        { sum = sum + Integer.parseInt(String.valueOf(str.charAt(i)));}
        System.out.println(sum);

        sum = IntStream.iterate(str.length() - 1, j -> j >= 0, j -> j - 1)
                .map(j -> str.charAt(j) - '0')
                .sum();
        System.out.println(sum);

        sum = IntStream.iterate(a, n -> n > 0, n -> n / 10)
                .map(n -> n % 10)
                .sum();

        System.out.println(sum);

        sum = String.valueOf(a)
                .chars()
                .map(c -> c - '0')
                .reduce(0, Integer::sum);

        System.out.println(sum);


    }
}
