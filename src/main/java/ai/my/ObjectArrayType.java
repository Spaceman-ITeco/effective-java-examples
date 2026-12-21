package ai.my;

import java.util.Arrays;

public class ObjectArrayType {
    public static void main(String[] args) {
        var xxx = new Object[]{
                new Object[]{
                        new boolean[]{true, false},
                        new boolean[]{false, true}
                },
                new Object[]{
                        new boolean[]{true, true},
                        new boolean[]{false, false}
                }
        };

        System.out.println(xxx.getClass().getSimpleName());        // Object[]
        System.out.println(xxx.length);                            // 2
        System.out.println(xxx[0].getClass().getSimpleName());     // Object[]
        System.out.println(((Object[]) xxx[0])[0].getClass().getSimpleName()); // boolean[]

        boolean[] first = (boolean[]) ((Object[]) xxx[0])[0];
        System.out.println(Arrays.toString(first));                // [true, false]

        // Сравнение содержимого — Arrays.deepEquals
        boolean[] a = {true, false};
        boolean[] b = {true, false};
        System.out.println(a.equals(b));                           // false — ссылки
        System.out.println(Arrays.equals(a, b));                   // true — содержимое
    }
}
