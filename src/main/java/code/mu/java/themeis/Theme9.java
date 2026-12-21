package code.mu.java.themeis;

import java.util.HashMap;
import java.util.Map;

public class Theme9 {
    public static void main(String[] args){

     String   text = "hello world";
        Map<Character, Integer>  charCount = test(text);
        System.out.println(charCount);
    }
    static Map<Character, Integer> test(String aaa) {
        Map<Character, Integer> result = new HashMap<>();
        for (char ch : aaa.toCharArray()) {
            result.put(ch, result.getOrDefault(ch, 0) + 1);
        }
        return result; }
}
