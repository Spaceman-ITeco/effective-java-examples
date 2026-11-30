package org.effectivejava.examples.chapter07.item48new;

import java.math.BigInteger;
import java.util.Scanner;
import java.util.stream.LongStream;

public class Pi {
    // Prime-counting stream pipeline - parallel version
    static long pi(long n) {
        return LongStream.rangeClosed(2, n)
                .parallel()
                .mapToObj(BigInteger::valueOf)
                .filter(i -> i.isProbablePrime(50))
                .count();
    }

    public static void main(String[] args) {
        System.out.println("Insert pi");
        Scanner scanner = new Scanner(System.in);
        long insert = scanner.nextLong();
    System.out.println(pi(insert));
    }
}
