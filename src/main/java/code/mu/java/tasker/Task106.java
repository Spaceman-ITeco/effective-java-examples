package code.mu.java.tasker;

import java.util.stream.IntStream;

//Дана строка. Проверьте, что эта строка состоит только из четных цифр.
public class Task106 {
    public static void main(String[] args){

        //String s  = "032413524A";
        String s  = "246882";

        IntStream.rangeClosed(0, s.length() - 1)
                .map(x -> s.charAt(x) - '0').filter(x -> x%2 != 0)
                .findFirst()
                .ifPresentOrElse(
                        x -> System.out.print("Не все символы строки четные цифры"),
                        () -> System.out.print("Все символы строки четные цифры")
                );
    }
}
