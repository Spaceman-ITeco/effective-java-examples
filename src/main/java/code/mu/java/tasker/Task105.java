package code.mu.java.tasker;

import java.util.Arrays;
import java.util.stream.Collectors;

//Дана строка. Сделайте заглавной последнюю букву каждого слова в этой строке.
public class Task105 {
    public static void main(String[] args){
        String str = "Однажды, в студеную зимнюю пору";
        String [] arr = str.replaceAll("[^\\p{L} ]", "").trim().split(" ");
        for (int i = 0; i<arr.length; i++)
            arr[i] = arr[i].substring(0, arr[i].length() - 1)
                    + Character.toUpperCase(arr[i].charAt(arr[i].length() - 1));
        System.out.println(Arrays.toString(arr));
        String result = Arrays.stream(arr)
                .map(w -> w.isEmpty() ? w
                        : w.substring(0, w.length() - 1)
                        + Character.toUpperCase(w.charAt(w.length() - 1)))
                .collect(Collectors.joining(" "));

        System.out.println(result);
    }
}
