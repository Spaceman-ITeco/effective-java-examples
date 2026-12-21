package code.mu.java.tasker;

import java.util.Arrays;
import java.util.stream.Collectors;

// Дан массив со строками:
// String[] arr = {"ab", "cd", "ef"};
//
// Получите массив символов этих строк:
// chars[] {'a', 'b', 'c', 'd', 'e', 'f'};
public class Task116 {
    public static void main(String[] args){
        String[] arr = {"ab", "cd", "ef"};
        String s = String.join("",arr);
        System.out.println(s);
        char [] chars = s.toCharArray();
        System.out.println(Arrays.toString(chars));
        System.out.println(Arrays.toString(String.join("",arr).toCharArray()));
        s = Arrays.stream(arr)
                .collect(Collectors.joining(""));

// или с префиксом и суффиксом
        String s2 = Arrays.stream(arr)
                .collect(Collectors.joining(", ", "[", "]"));

        System.out.println(Arrays.toString(s.toCharArray()));    // "Java, is, great"
        System.out.println(Arrays.toString(s2.toCharArray()));
        StringBuilder sb = new StringBuilder();
        for (String w : arr) {
            if (sb.length() > 0) sb.append(", ");
            sb.append(w);
        }
        String s1 = sb.toString();
        System.out.println(Arrays.toString(s1.toCharArray()));
    }
}
