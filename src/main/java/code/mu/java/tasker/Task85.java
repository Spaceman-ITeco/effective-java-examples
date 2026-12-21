package code.mu.java.tasker;

import java.util.Arrays;

// Дана строка:
// String str = "abc def jhi";
//
// Получите массив слов из этой строки:
// String[] {"abc, "def", jhi"}
public class Task85 {
    public static void main(String[] args){
        String s = "abc def jhi";
        String[] parts = s.split(" ");

        System.out.println(Arrays.toString(parts));
}
}