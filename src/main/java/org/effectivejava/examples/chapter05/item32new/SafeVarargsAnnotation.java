package org.effectivejava.examples.chapter05.item32new;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;

public class SafeVarargsAnnotation {
    // Safe method with a generic varargs parameter
    @SafeVarargs
    static <T> List<T> flatten(List<? extends T>... lists) {
        List<T> result = new ArrayList<>();
        for (List<? extends T> list : lists)
            result.addAll(list);
        return result;
    }

    private static final Random rnd = new Random();
    static <T> List<T> pickTwo(T a, T b, T c) {
        switch(rnd.nextInt(3)) {
            case 0: return List.of(a, b);
            case 1: return List.of(a, c);
            case 2: return List.of(b, c);
        }
        throw new AssertionError();
    }
    public static void main(String[] args) {
        List<String> attributes = pickTwo("Good", "Fast", "Cheap");

        System.out.println(Arrays.toString(attributes.toArray()));
    }
}
