package ai.my;

import java.util.ArrayList;
import java.util.List;

public class AutoboxingDemo {
    public static void main(String[] args) {
        // 1. Бокс и unbox
        Integer boxed = 42;           // autoboxing
        int unboxed = boxed;          // auto-unboxing
        System.out.println("бокс:   " + boxed);
        System.out.println("unbox:  " + unboxed);

        // 2. Коллекция — обязательный бокс
        List<Integer> list = new ArrayList<>();
        for (int i = 0; i < 5; i++) list.add(i);   // бокс
        System.out.println("list:   " + list);

        // 3. Арифметика — unbox + box
        Integer a = 10, b = 20;
        int sum = a + b;              // unbox, int-сложение
        Integer sumBoxed = a + b;     // unbox + box
        System.out.println("sum:    " + sum);
        System.out.println("boxed:  " + sumBoxed);

        // 4. Кэш
        Integer x1 = 127, x2 = 127;
        Integer y1 = 128, y2 = 128;
        System.out.println("127 == 127: " + (x1 == x2));   // true
        System.out.println("128 == 128: " + (y1 == y2));   // false
        System.out.println("128 equals: " + y1.equals(y2)); // true

        // 5. NPE при unbox
        Integer nullInt = null;
        try {
            int n = nullInt;          // NPE
        } catch (NullPointerException e) {
            System.out.println("NPE на unbox null — ожидаемо");
        }

        // 6. Тернарный оператор
        Integer maybe = null;
        try {
            int r = false ? 0 : maybe;   // NPE, хотя ветка не выбрана
        } catch (NullPointerException e) {
            System.out.println("NPE в тернарном — тоже ловушка");
        }
    }
}
