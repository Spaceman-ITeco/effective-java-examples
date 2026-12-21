package code.mu.java.tasker;

import java.util.stream.IntStream;

// Дана некоторая строка:
// "1203405"
//
// Найдите позицию последнего нуля в строке.
public class Task96 {
    public static void main(String[] args){
        String s = "1203405";
        int index  = s.lastIndexOf("0");
        System.out.println(index);
        int pos = IntStream.range(0, s.length())
                .filter(i -> s.charAt(i) == '0')
                .max()
                .orElse(-1);

        System.out.println(pos);   // 3
        int lastIndex = IntStream.range(0, s.length())
                .filter(i -> s.charAt(i) == '0')
                .boxed()
                .reduce((a, b) -> b)        // взять последний
                .orElse(-1);

        System.out.println(lastIndex);       // 6
        int lastIndex1 = IntStream.iterate(s.length() - 1, i -> i >= 0, i -> i - 1)
                .filter(i -> s.charAt(i) == '0')
                .findFirst()
                .orElse(-1);

        System.out.println(lastIndex1);       // 6
    }
}
