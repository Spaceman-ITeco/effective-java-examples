package forwork.ccsp.chapter5;

import java.util.*;
import java.util.BitSet;
import java.util.function.ToDoubleFunction;
import java.util.random.RandomGenerator;

/**
 * Хромосома — битовая строка произвольной длины.
 * Фитнес задаётся извне, чтобы один класс подходил для разных задач.
 */
public class BitString extends Chromosome<BitString> {

    private static final double MUTATION_RATE_PER_BIT = 0.02;

    private final BitSet bits;
    private final int length;
    private final ToDoubleFunction<BitString> fitnessFn;
    private final RandomGenerator rng;

    // ---------- Конструкторы ----------

    /** Случайная битовая строка с заданной функцией фитнеса. */
    public BitString(int length, ToDoubleFunction<BitString> fitnessFn, RandomGenerator rng) {
        if (length <= 0) throw new IllegalArgumentException("length > 0");
        this.length = length;
        this.fitnessFn = Objects.requireNonNull(fitnessFn);
        this.rng = Objects.requireNonNull(rng);
        this.bits = new BitSet(length);
        for (int i = 0; i < length; i++) {
            if (rng.nextBoolean()) bits.set(i);
        }
    }

    /** Внутренний конструктор для копий и потомков. */
    private BitString(BitSet bits, int length,
                      ToDoubleFunction<BitString> fitnessFn,
                      RandomGenerator rng) {
        this.bits = (BitSet) bits.clone();
        this.length = length;
        this.fitnessFn = fitnessFn;
        this.rng = rng;
    }

    // ---------- Chromosome API ----------

    @Override
    public double fitness() {
        return fitnessFn.applyAsDouble(this);
    }

    /**
     * Двухточечный кроссовер — стандарт для битовых строк.
     * Родители не изменяются.
     */
    @Override
    public List<BitString> crossover(BitString other) {
        if (this.length != other.length) {
            throw new IllegalArgumentException("Разная длина хромосом");
        }
        int p1 = rng.nextInt(length);
        int p2 = rng.nextInt(length);
        if (p1 > p2) { int t = p1; p1 = p2; p2 = t; }

        BitSet c1 = new BitSet(length);
        BitSet c2 = new BitSet(length);
        for (int i = 0; i < length; i++) {
            boolean inMiddle = (i >= p1 && i < p2);
            if (inMiddle) {
                if (other.bits.get(i)) c1.set(i);
                if (this.bits.get(i))  c2.set(i);
            } else {
                if (this.bits.get(i))  c1.set(i);
                if (other.bits.get(i)) c2.set(i);
            }
        }
        return List.of(
                new BitString(c1, length, fitnessFn, rng),
                new BitString(c2, length, fitnessFn, rng)
        );
    }

    /** Инвертирует каждый бит с вероятностью MUTATION_RATE_PER_BIT. */
    @Override
    public void mutate() {
        for (int i = 0; i < length; i++) {
            if (rng.nextDouble() < MUTATION_RATE_PER_BIT) {
                bits.flip(i);
            }
        }
    }

    @Override
    public BitString copy() {
        return new BitString(bits, length, fitnessFn, rng);
    }

    // ---------- Утилиты для задач ----------

    /** Значение бита по индексу 0..length-1. */
    public boolean get(int i) {
        return bits.get(i);
    }

    public int length() {
        return length;
    }

    /**
     * Читает подстроку [from, to) как беззнаковое целое.
     * Бит from — старший, бит to-1 — младший.
     */
    public int decodeInt(int from, int to) {
        if (from < 0 || to > length || from >= to) {
            throw new IllegalArgumentException("Bad range: [" + from + ", " + to + ")");
        }
        int value = 0;
        for (int i = from; i < to; i++) {
            value = (value << 1) | (bits.get(i) ? 1 : 0);
        }
        return value;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder(length);
        for (int i = 0; i < length; i++) sb.append(bits.get(i) ? '1' : '0');
        return sb.toString();
    }
}