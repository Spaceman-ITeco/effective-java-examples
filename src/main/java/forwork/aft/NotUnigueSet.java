package forwork.aft;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class NotUnigueSet {
    public static void main(String[] args) {
        String str = "one two three four two five one nine three one";
        List<String> words = List.of(str.split(" "));
        System.out.println(notUnique(words));
    }

    public static Set<String> notUnique(List<String> words){
        Set<String> unique = new HashSet<>();
        Set<String> notUnique = new HashSet<>();
        for(String word: words){
            if(!unique.add(word)){
                notUnique.add(word);
            }
        }
        return notUnique;
    }
}
