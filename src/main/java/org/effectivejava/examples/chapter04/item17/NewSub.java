package org.effectivejava.examples.chapter04.item17;

import java.time.Instant;

public final class NewSub extends Super {
    // Blank final, set by constructor
    private final Instant instant;
    NewSub() {
        instant = Instant.now();
    }
    // Overriding method invoked by superclass constructor
    @Override
    public void overrideMe() {
        System.out.println(instant);
    }
    public static void main(String[] args) {
        NewSub newSub = new NewSub();
        newSub.overrideMe();
    }
}