package code.mu.java.tasker;

import java.util.Arrays;

// Дано число из 6-ти цифр
// int num = 123321;
//
// Проверьте, что сумма первых трех цифр равняется сумме вторых трех цифр.
public class Task74 {
    public static void main(String[] args){
        int num = 123321;

        String s = Integer.toString(Math.abs(num));
        int [] first =  new int[s.length()/2];
        int [] second = new int[s.length()/2];
        for (int i = 0; i<s.length()/2; i++)
            first[i] =  s.charAt(i) - '0';
        for (int i = 0; i<s.length()/2; i++)
            second[i] =  s.charAt(i+3) - '0';
        System.out.print("сумма первых трех цифр равняется сумме вторых трех цифр: ");
        System.out.println(Arrays.stream(first).sum()==Arrays.stream(second).sum());

        int[] digits = s
                .chars()
                .map(c -> c - '0')
                .limit(3)
                .toArray();

        int[] digits1 = s
                .chars()
                .map(c -> c - '0')
                .skip(s.length()-3)
                .toArray();

        System.out.print("сумма первых трех цифр равняется сумме вторых трех цифр: ");
        System.out.println(Arrays.stream(digits).sum()==Arrays.stream(digits1).sum());

    }
}
