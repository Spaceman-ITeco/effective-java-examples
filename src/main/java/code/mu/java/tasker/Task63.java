package code.mu.java.tasker;

// Дан массив со строками:
// String[] arr = {"ab", "cd", "ef"};
//
// Получите массив символов этих строк:
// char[] {'a', 'b', 'c', 'd', 'e', 'f'}

import java.util.Arrays;

public class Task63 {
    public static void main(String[] args){
        String[] arr = {"ab", "cd", "ef"};
        char[][] chars = new char[arr.length][];
        for (int i = 0; i < arr.length; i++) {
            chars[i] = arr[i].toCharArray();
        }

        System.out.println(Arrays.deepToString(chars));

        StringBuilder sb = new StringBuilder();
        for (char[] row : chars) sb.append(row);
        char[] flat1 = sb.toString().toCharArray();

        System.out.println(Arrays.toString(flat1));

        StringBuilder sb1 = new StringBuilder();
        for (String w : arr) sb1.append(w);

        char[] chars1 = sb1.toString().toCharArray();

        System.out.println(Arrays.toString(chars1));
    }
}
