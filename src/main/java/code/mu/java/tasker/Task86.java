package code.mu.java.tasker;

import java.util.Arrays;

// Дано целое число:
// int num = 1204;
//
// Проверьте, содержит ли это число цифру 0.
public class Task86 {
    public static void main(String[] args){
        int num = 1204;
        String s = Integer.toString(Math.abs(num));
        int [] first =  new int[s.length()];
    for (int i = 0; i < first.length; i++) {
      first[i] = s.charAt(i) - '0';
      if (first[i] == 0) System.out.printf("Число %d содержит 0", num);
            }
        System.out.println();
        char digit = '0';

        boolean contains = Integer.toString(Math.abs(num))
                .contains(String.valueOf(digit));

        System.out.printf("Число %d содержит 0 %b", num, contains);

    }
}
