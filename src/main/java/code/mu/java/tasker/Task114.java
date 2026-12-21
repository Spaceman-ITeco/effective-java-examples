package code.mu.java.tasker;

import java.util.stream.IntStream;

// Дана некоторая строка, например, вот такая:
// String str = "023m0df0dfg0";
//
// Выведите в консоль позиции всех нулей в этой в строке.
public class Task114 {
    public static void main(String[] args){
        String str = "023m0df0dfg0";
        IntStream.range(0, str.length())
                .filter(i -> str.charAt(i) == '0').forEach(System.out::println);
    }
}
