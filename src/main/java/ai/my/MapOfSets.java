package ai.my;

import java.util.Map;
import java.util.Set;

public class MapOfSets {
    public static void main(String[] args) {
        var xxx = Map.of(
                1, Set.of("a", "b", "c"),
                2, Set.of("d", "e", "f")
        );

        System.out.println(xxx);
        // {1=[a, b, c], 2=[d, e, f]} — порядок может отличаться

        System.out.println(xxx.get(1));              // [a, b, c]
        System.out.println(xxx.get(1).contains("b")); // true
        System.out.println(xxx.size());              // 2

        // Оба уровня неизменяемы
        // xxx.put(3, Set.of("g"));                  // ❌ UnsupportedOperationException
        // xxx.get(1).add("z");                       // ❌ UnsupportedOperationException
    }
}