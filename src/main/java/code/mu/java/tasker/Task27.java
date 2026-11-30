package code.mu.java.tasker;

import java.util.stream.IntStream;

// Дано некоторое число:
// 12345
//
// Переверните его:
// 54321
public class Task27 {
    public static void main(String[] args){

        int a = 12345;

        String str = Integer.toString(a);

        int i;
        for (i = str.length()-1; i>=0;i--)
        { System.out.print(Integer.parseInt(String.valueOf(str.charAt(i))));}
        System.out.println();
        IntStream.range(0, str.length())
                .map(j -> str.length() - 1 - j)   // разворачиваем индекс
                .forEach(j -> System.out.print(Integer.parseInt(String.valueOf(str.charAt(j)))));
        System.out.println();
        IntStream.iterate(str.length() - 1, ik-> ik >= 0, ik -> ik - 1)
                .forEach(ik -> System.out.print(Integer.parseInt(String.valueOf(str.charAt(ik)))));


}
}
