package ai.my;

import java.util.List;

public class NestedList3Levels {
    public static void main(String[] args) {
        var xxx = List.of(
                List.of(List.of(1, 2), List.of(3, 4)),
                List.of(List.of(5, 6), List.of(7, 8))
        );

        System.out.println(xxx);
        // [[[1, 2], [3, 4]], [[5, 6], [7, 8]]]

        System.out.println(xxx.size());                    // 2 — внешних элементов
        System.out.println(xxx.get(0).size());             // 2 — в первой группе
        System.out.println(xxx.get(0).get(1));             // [3, 4]
        System.out.println(xxx.get(0).get(1).get(0));      // 3
        System.out.println(xxx.get(1).get(0).get(1));      // 6

        // Все три уровня неизменяемы
        // xxx.add(...);                                   // ❌ UnsupportedOperationException
        // xxx.get(0).add(...);                            // ❌
        // xxx.get(0).get(0).add(9);                       // ❌
    }
}