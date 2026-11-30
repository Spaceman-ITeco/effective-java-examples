package code.mu.java.tasker;

import java.util.stream.IntStream;

// ƒана некотора€ строка:
// String str = "abcde";
//
// ѕереберите и выведите в консоль по очереди все символы с конца строки.
public class Task15 {
    public static void main(String[] args){

        String str = "abcde";
        int i;
        for (i = str.length()-1; i>=0;i--)
        { System.out.print( str.charAt(i)  + " ");}
        System.out.println();
        IntStream.range(0, str.length())
                .map(j -> str.length() - 1 - j)   // разворачиваем индекс
                .forEach(j -> System.out.print(str.charAt(j) + " "));
        System.out.println();
        IntStream.iterate(str.length() - 1, ik-> ik >= 0, ik -> ik - 1)
                .forEach(ik -> System.out.print(str.charAt(ik) + " "));
    }
}
