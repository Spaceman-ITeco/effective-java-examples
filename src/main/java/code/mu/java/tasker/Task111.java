package code.mu.java.tasker;

import java.util.stream.IntStream;

// Дана некоторая строка:
// "12034050607"
//
// Найдите позицию третьего нуля в строке.
public class Task111 {
    public static void main(String[] args){
        String s = "12034050607";
        int index  = IntStream.range(0, s.length())
                .filter(i -> s.charAt(i) == '0') .skip(2)                 // пропустить первые два нуля
                .findFirst()             // третий
                .orElse(-1);
        System.out.println(index);
        // 1. Цикл
        System.out.println("цикл:    " + thirdZeroLoop(s));    // 11

        // 2. indexOf
        System.out.println("indexOf: " + thirdZeroIndexOf(s)); // 11
    }
    static int thirdZeroLoop(String s) {
        int count = 0;
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == '0' && ++count == 3) return i;
        }
        return -1;
    }

    static int thirdZeroIndexOf(String s) {
        int pos = -1;
        for (int k = 0; k < 3; k++) {
            pos = s.indexOf('0', pos + 1);
            if (pos < 0) return -1;
        }
        return pos;
    }
}
