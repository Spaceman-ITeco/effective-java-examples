package org.effectivejava.examples.chapter08.item53new;

public class VarargsSum {
    // Simple use of varargs
    static int sum(int... args) {
        int sum = 0;
        for (int arg : args)
            sum += arg;
        return sum;
    }

    public static void main(String[] args) {
       System.out.println( sum(1,3,6));
    }
}
