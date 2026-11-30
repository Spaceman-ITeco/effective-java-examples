package forwork.aft;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class NotUniqueStream {
    public static void main(String[] args) {
        String str = "one two three four two five one nine three one";
        List<String> words = List.of(str.split(" "));
        System.out.println(notUnique(words));
    }

    public static Set<String> notUnique(List<String> words){
        return words.stream()
                .filter(word -> words.lastIndexOf(word) != words.indexOf(word))
                .collect(Collectors.toSet());
    }
}
