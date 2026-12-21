package ai.my;

import java.util.Map;

public class EntryDemo {
    public static void main(String[] args) {
        // 1. Map.entry — статический метод, возвращает Map.Entry
        Map.Entry<String, Integer> pair = Map.entry("key", 42);

        System.out.println(pair);              // key=42
        System.out.println(pair.getKey());     // key
        System.out.println(pair.getValue());   // 42
        System.out.println(pair.getClass());   // class java.util.KeyValueHolder

        // 2. Map.Entry — не Map
        // pair.size();                        // ❌ нет метода
        // pair.put("x", 1);                   // ❌ нет метода

        // 3. Map.entry используется внутри Map.of
        Map<String, Integer> map = Map.of(
                "a", 1,
                "b", 2,
                "c", 3
        );

        // 4. Для большого числа пар — Map.ofEntries с Map.entry
        Map<String, Integer> big = Map.ofEntries(
                Map.entry("a", 1),
                Map.entry("b", 2),
                Map.entry("c", 3)
        );

        // 5. entrySet — множество Entry
        for (Map.Entry<String, Integer> e : big.entrySet()) {
            System.out.println(e.getKey() + " → " + e.getValue());
        }
    }
}