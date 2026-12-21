package code.mu.java.themeis;

import java.util.stream.Collectors;
import java.util.stream.IntStream;

// Дана строка:
// String str = "apple,banana,cherry";
//
// Разделите строку по запятой и подсчитайте количество частей.
public class Theme14 {
    public static void main(String[] args){

        String str = "apple,banana,cherry";
        int count = (str.split(",")).length;
        System.out.println(count);

    // Дана строка:
    // String str = "Hello World";
    //
    // Найдите индекс первого вхождения символа "W".
        String str1 = "Hello World";
        int index = IntStream.range(0, str1.length())
                .filter(i -> str1.charAt(i) == 'W')             // пропустить первые два нуля
                .findFirst()             // третий
                .orElse(-1);
        System.out.println(index);
    // Дана строка:
    // String str = "abcde";
    //
    // Переверните строку задом наперед.
        String str2 = "abcde";
        String finalStr = str2;
        str2 = IntStream.iterate(str2.length() - 1, i -> i >= 0, i -> i - 1)
                .mapToObj(i -> String.valueOf(finalStr.charAt(i)))
                .collect(Collectors.joining());
        System.out.println(str2);
        String finalStr1 = str2;
        str2 = IntStream.range(0, str2.length())
                .map(i -> finalStr1.length() - 1 - i)
                .mapToObj(i -> String.valueOf(finalStr1.charAt(i)))
                .collect(Collectors.joining());
        System.out.println(str2);
    //         Дана строка:
    // String str = "Hello World";
    //
    // Преобразуйте строку к верхнему регистру.
        System.out.println(str1.toUpperCase());
    // Дана строка:
    // String str = "Hello World";
    //
    // Получите подстроку с 6 по 10 символ.
        System.out.println(str1.substring(5,9));
    // Дана строка:
    // String str = " kotlin ";
    //
    // Удалите пробелы в начале и конце строки.
        String str3 = " kotlin ";
        System.out.println(str3.stripTrailing());
    // Дана строка:
    // String str = "hello";
    //
    // Замените все вхождения символа "l" на "L".
        String str4 = "hello";
        System.out.println(str4.replace("l","L"));

  }
}
