package org.effectivejava.examples.chapter08.item53new;

public class MinVarargs {
    // The right way to use varargs to pass one or more arguments
    static int min(int firstArg, int... remainingArgs) {
        int min = firstArg;
        for (int arg : remainingArgs)
            if (arg < min)
                min = arg;
        return min;
    }

    public static void main(String[] args) {
        System.out.println(min(6,8,-11));
    }
}
