package code.mu.java.tasker;

import java.util.stream.IntStream;

// Дано некоторое целое число:
// int num = 12345;
//
// Найдите сумму всех его четных цифр.
public class Task42 {
    public static void main(String[] args){
        int num = 12345;
        String s = Integer.toString(Math.abs(num));

        int[] digits = new int[s.length()];
        for (int i = 0; i < s.length(); i++) {
            digits[i] = s.charAt(i) - '0';
        }
        int sum = 0;
        for (int i = 0; i<digits.length; i++ )
            if(digits[i]%2==0)
                sum = sum + digits[i];
        System.out.println(sum);
        digits = String.valueOf(Math.abs(num))
                .chars()
                .map(c -> c - '0')
                .toArray();
        sum = IntStream.rangeClosed(0,digits.length)
                .filter(j -> j % 2 == 0)
                .sum();
        System.out.println(sum);



    }
}
