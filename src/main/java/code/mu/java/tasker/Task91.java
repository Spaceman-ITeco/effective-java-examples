package code.mu.java.tasker;

import java.util.Arrays;

// Дано некоторое целое число:
// int num = 1357;
//
// Проверьте, что все цифры этого числа являются нечетными.
public class Task91 {
    public static void main(String[] args){
        int num = 139597;
        String s = Integer.toString(Math.abs(num));
        int [] first =  new int[s.length()];
        boolean found = false;
        for (int i = 0; i < first.length; i++)
        { first[i] = s.charAt(i) - '0';
        if (first[i] % 2== 0)
        { System.out.printf("Не все цифры  числа %d нечетные", num);found = true;break;}}
    if (!found) System.out.printf("Все цифры  числа %d нечетные", num);

        System.out.println();
        Arrays.stream(first)
                .filter(x -> x%2 == 0)
                .findFirst()
                .ifPresentOrElse(
                        x -> System.out.printf("Не все цифры  числа %d нечетные", num),
                        () -> System.out.printf("Все цифры  числа %d нечетные", num)
                );
    }
}
