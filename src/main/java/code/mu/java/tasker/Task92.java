package code.mu.java.tasker;

import java.util.Arrays;
import java.util.stream.IntStream;

// Дано некоторое число:
// int 12345
//
// Получите массив цифр этого числа:
// byte[] {1, 2, 3, 4, 5}
public class Task92 {
    public static void main(String[] args){
        int i = 12346;
        byte [] b = new byte[String.valueOf(i).length()];
        for (int j = 0; j<b.length;j++)
            b[j] = (byte) (String.valueOf(i).charAt(j) -'0');
        System.out.println(Arrays.toString(b));
        int[] b1 = IntStream.rangeClosed(0,String.valueOf(i).length() -1)
                .map(x -> String.valueOf(i).charAt(x) -'0')
                .toArray();
        System.out.println(Arrays.toString(b1));
    }
}
