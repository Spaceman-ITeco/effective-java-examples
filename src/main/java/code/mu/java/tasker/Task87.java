package code.mu.java.tasker;

import java.util.stream.Collectors;
import java.util.stream.IntStream;

// Дано некоторое слово:
// "abcba"
//
// Проверьте, что это слово читается одинаково с любой стороны.
public class Task87 {
    public static void main(String[] args){
     String s = "abcba";
     String s1 = "";
     for (int i=s.length()-1; i>=0;i--)
         s1 = s1 + s.charAt(i);
     System.out.println(s1.equals(s));
        // 1. Развернуть через iterate
        String rev1 = IntStream.iterate(s.length() - 1, i -> i >= 0, i -> i - 1)
                .mapToObj(i -> String.valueOf(s.charAt(i)))
                .collect(Collectors.joining());
        System.out.println("iterate:      " + rev1 + " → " + rev1.equals(s));   // abcba → true

        // 2. Развернуть через range
        String rev2 = IntStream.range(0, s.length())
                .map(i -> s.length() - 1 - i)
                .mapToObj(i -> String.valueOf(s.charAt(i)))
                .collect(Collectors.joining());
        System.out.println("range:        " + rev2 + " → " + rev2.equals(s));   // abcba → true

        // 3. Палиндром без разворота — лучший вариант
        boolean isPal = IntStream.range(0, s.length() / 2)
                .allMatch(i -> s.charAt(i) == s.charAt(s.length() - 1 - i));
        System.out.println("allMatch:     " + isPal);                            // true

        // 4. StringBuilder
        boolean isPal2 = new StringBuilder(s).reverse().toString().equals(s);
        System.out.println("StringBuilder:" + isPal2);                           // true

        // 5. Не палиндром
        String notPal = "abcde";
        boolean notPalCheck = IntStream.range(0, notPal.length() / 2)
                .allMatch(i -> notPal.charAt(i) == notPal.charAt(notPal.length() - 1 - i));
        System.out.println("abcde:        " + notPalCheck);                      // false
    }
}
