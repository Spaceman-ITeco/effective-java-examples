package ai.my;

import java.util.List;
import java.util.Map;

public class MapOfLists {
    public static void main(String[] args) {
        var xxx = Map.of(
                "first", List.of(1, 2, 3),
                "second", List.of(4, 5, 6)
        );

        System.out.println(xxx);
        // {first=[1, 2, 3], second=[4, 5, 6]}

        System.out.println(xxx.get("first"));        // [1, 2, 3]
        System.out.println(xxx.get("second").get(1)); // 5
        System.out.println(xxx.size());               // 2

        // Оба уровня неизменяемы
        // xxx.put("third", List.of(7, 8));           // ❌ UnsupportedOperationException
        // xxx.get("first").add(9);                    // ❌ UnsupportedOperationException
    }
}
