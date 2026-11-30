package code.mu.java.tasker;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

// Даны три символа:
// char chr1 = 'a';
// char chr2 = 'b';
// char chr3 = 'c';
//
// Слейте эти символы в строку:
// String "abc"
public class Task19 {
    public static void main(String[] args){
        char chr1 = 'a';
        char chr2 = 'b';
        char chr3 = 'c';

        String abc = "" +  chr1 + chr2 + chr3;
        System.out.print(abc);
        System.out.println();
        List<Character> chars = new ArrayList<>();
        chars.add(chr1);
        chars.add(chr2);
        chars.add(chr3);
        String s = chars.stream()
                .map(String::valueOf)
                .collect(Collectors.joining());
        System.out.print(s);

    }
}
