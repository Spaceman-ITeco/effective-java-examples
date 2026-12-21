package ai.my;

import java.util.List;
import java.util.Map;

public class NestedType {
    public static void main(String[] args) {
        var xxx = List.of(
                Map.of(
                        "coordinates", List.of(
                                List.of(1.0, 2.0),
                                List.of(3.0, 4.0)
                        )
                )
        );

        System.out.println(xxx);
        // [{coordinates=[[1.0, 2.0], [3.0, 4.0]]}]

        // Доступ по цепочке
        System.out.println(xxx.get(0).get("coordinates"));         // [[1.0, 2.0], [3.0, 4.0]]
        System.out.println(xxx.get(0).get("coordinates").get(0));  // [1.0, 2.0]
        System.out.println(xxx.get(0).get("coordinates").get(1).get(0)); // 3.0

        // Все уровни неизменяемы
        // xxx.get(0).get("coordinates").get(0).add(9.0);           // ❌ UnsupportedOperationException
    }
}