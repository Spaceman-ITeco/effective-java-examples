package org.effectivejava.examples.chapter08.item54new;

import java.util.*;

public class NullMax {
    // Returns maximum value in collection as an Optional<E>
    public static <E extends Comparable<E>>
    Optional<E> max(Collection<E> c) {
        if (c.isEmpty())
            return Optional.empty();

        E result = null;
        for (E e : c)
            if (result == null || e.compareTo(result) > 0)
                result = Objects.requireNonNull(e);
        return Optional.of(result);
    }
    // Returns max val in collection as Optional<E> - uses stream
    public static <E extends Comparable<E>>
    Optional<E> max1(Collection<E> c) {
        return c.stream().max(Comparator.naturalOrder());
    }
    public static void main(String[] args) {
        Collection<Integer> collection=new TreeSet<>();
        collection.add(7);
        collection.add(-12);
        collection.add(-12);

        System.out.println(max(collection));
        System.out.println(max1(collection));

    }
}
