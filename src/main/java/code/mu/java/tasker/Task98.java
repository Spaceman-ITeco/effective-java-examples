package code.mu.java.tasker;

// Дана строка:
// String str = "abc def jhi";
//
// Подсчитайте количество слов в этой строке.

import java.util.Arrays;
import java.util.List;
import java.util.StringTokenizer;
import java.util.regex.Pattern;

public class Task98 {

    public static void main(String[] args){
        String str = "abc def jhi";
        String [] count = str.split(" ");
        System.out.println(count.length);
        long wordCount = Arrays.stream(str.split(" "))
                .count();

        System.out.println(wordCount);
        wordCount = Pattern.compile(" ")
                .splitAsStream(str)
                .count();

        System.out.println(wordCount);   // 3
        wordCount = Arrays.stream(str.trim().split("\\s+"))
                .count();

        System.out.println(wordCount);
        wordCount = Arrays.stream(str.split(" "))
                .filter(s -> !s.isEmpty())
                .count();

        System.out.println(wordCount);
        List<String> words = Arrays.stream(str.split(" "))
                .toList();                      // Java 16+

        System.out.println(words);             // [abc, def, jhi]
        System.out.println(words.size());      // 3


        int count1 = new StringTokenizer(str).countTokens();
        System.out.println(count1);   // 3
    }
}
