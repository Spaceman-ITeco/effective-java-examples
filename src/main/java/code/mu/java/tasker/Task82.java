package code.mu.java.tasker;

// Дана некоторая строка.
// "1203405"
//
// Найдите позицию первого нуля в строке.

import java.util.Arrays;
import java.util.stream.IntStream;

public class Task82 {public static void main(String[] args){
    String s = "1203405";
    int index  = s.indexOf("0");
    System.out.println(index);
    int pos = IntStream.range(0, s.length())
            .filter(i -> s.charAt(i) == '0')
            .findFirst()
            .orElse(-1);

    System.out.println(pos);   // 3
}}
