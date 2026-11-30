package forwork.aft;

import java.io.*;
import java.util.*;

class MyCode {
    public static void main (String[] args) {
        System.out.println(new Fraction(1, 2).equals(new Fraction(45, 90)));
        System.out.println(new Fraction(2, 7).add(new Fraction(3, 8)));
    }
}

class Fraction {

    private final int numerator;
    private final int denominator;

    public Fraction(int numerator, int denominator) {
        if (denominator == 0) {
            throw new IllegalArgumentException("Division by zero attempt detected");
        }
        this.numerator = numerator;
        this.denominator = denominator;
    }

    public Fraction add(Fraction other) {
        int resultNumerator = (this.numerator * other.denominator) + (other.numerator * this.denominator);
        int resultDenominator = this.denominator * other.denominator;
        return new Fraction(resultNumerator, resultDenominator);
    }

    public String toString() {
        return "'%s / %s'".formatted(numerator, denominator);
    }

    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Fraction fraction = (Fraction) o;
        return  (double) numerator / denominator == (double) fraction.numerator / fraction.denominator;
    }

    @Override
    public int hashCode() {
        return Objects.hash(numerator, denominator);
    }
}