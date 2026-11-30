package org.effectivejava.examples.chapter05.item30new;

import java.util.Set;

import static org.effectivejava.examples.chapter05.item28.Union.union;

public class GenericStatic {
    // Simple program to exercise generic method
    public static void main(String[] args) {
        Set<String> guys = Set.of("Tom", "Dick", "Harry");
        Set<String> stooges = Set.of("Larry", "Moe", "Curly");
        Set<String> aflCio = union(guys, stooges);
        System.out.println(aflCio);
    }
}
