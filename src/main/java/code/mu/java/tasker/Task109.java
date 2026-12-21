package code.mu.java.tasker;

import java.util.Arrays;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

// Дано некоторое число, например, такое:
// int num = 123789;
//
// Удалите из этого числа все нечетные цифры. В нашем случае получится такой результат:
// 28
public class Task109 {
    public static void main(String[] args){
        int num = 123789;
        int []  even = IntStream.rangeClosed(0, String.valueOf(num).length() - 1)
                .map(x -> String.valueOf(num).charAt(x) - '0')
                .filter(j -> j%2==0).toArray();
        String s = "";
        for (int i =0; i<even.length;i++)
            s = s +  even[i];
       int num1 = Integer.parseInt(s);

        System.out.println(num1);
        num1 = Integer.parseInt(String.valueOf(num).replaceAll("[13579]", ""));

        System.out.println(num1);
        num1 = Integer.parseInt(
                String.valueOf(num).chars()
                        .filter(c -> (c - '0') % 2 == 0)
                        .mapToObj(c -> String.valueOf((char) c))
                        .collect(Collectors.joining())
        );

        System.out.println(num1);   // 28
        StringBuilder sb = new StringBuilder();
        for (char c : String.valueOf(num).toCharArray()) {
            if ((c - '0') % 2 == 0) sb.append(c);
        }
        int num2 = Integer.parseInt(sb.toString());

        System.out.println(num2);
    }
}
