package code.mu.java.themeis;

import java.util.ArrayList;
import java.util.List;

public class Theme7 {
    public static void main(String[] args){
        List<String>  words = List.of("cat", "dog", "elephant", "fox");
        List<String> longWords = test(words);
        System.out.println(longWords);
    }
    static List<String> test(List<String> aaa) { List<String> result = new ArrayList<>(); for (String str : aaa) { if (str.length() > 3) { result.add(str); } } return result; }
}
