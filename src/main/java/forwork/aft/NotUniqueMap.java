package forwork.aft;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class NotUniqueMap {
    public static void main(String[] args) {
        String str = "one two three four two five one nine three one";
        List<String> words = List.of(str.split(" "));
        System.out.println(notUnique(words));
    }

    public static List<String> notUnique(List<String> words){
        Map<String, Integer> counts = new HashMap<>();
        List<String> result = new ArrayList<>();
        for(String word: words){
            if(counts.containsKey(word)){
                counts.put(word, counts.get(word)+1);
            }else{
                counts.put(word, 1);
            }
        }
        for(String word : counts.keySet()){
            if(counts.get(word)>1 && !result.contains(word)){
                result.add(word);
            }
        }
        return result;
    }
}
