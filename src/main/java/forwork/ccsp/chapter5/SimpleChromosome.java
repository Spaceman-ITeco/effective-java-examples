package forwork.ccsp.chapter5;

import java.util.ArrayList;
import java.util.BitSet;
import java.util.List;
import java.util.random.RandomGenerator;

public class SimpleChromosome extends Chromosome<SimpleChromosome> {

    private static final double MUTATION_RATE = 0.01; // на бит
    private static final int    CROSSOVER_POINTS = 1;

    private final BitSet genes;
    private final int length;

    // ---------- Конструкторы ----------

    public SimpleChromosome(int length, RandomGenerator rng) {
        this.length = length;
        this.genes = new BitSet(length);
        for (int i = 0; i < length; i++) {
            if (rng.nextBoolean()) genes.set(i);
        }
    }

    private SimpleChromosome(BitSet genes, int length) {
        this.length = length;
        this.genes = (BitSet) genes.clone();
    }

    // ---------- Фабрика начальной популяции ----------

    public static List<SimpleChromosome> randomPopulation(
            int size, int length, RandomGenerator rng) {
        List<SimpleChromosome> population = new ArrayList<>(size);
        for (int i = 0; i < size; i++) {
            population.add(new SimpleChromosome(length, rng));
        }
        return population;
    }

    // ---------- Chromosome API ----------

    /** Фитнес = число установленных битов. Оптимум = length. */
    @Override
    public double fitness() {
        return genes.cardinality();
    }

    @Override
    public List<SimpleChromosome> crossover(SimpleChromosome other) {
        if (this.length != other.length) {
            throw new IllegalArgumentException("Разная длина хромосом");
        }

        BitSet child1 = new BitSet(length);
        BitSet child2 = new BitSet(length);

        // Одноточечный кроссовер
        int point = 1 + rngHolder.nextInt(length - 1);

        for (int i = 0; i < length; i++) {
            if (i < point) {
                if (genes.get(i))       child1.set(i);
                if (other.genes.get(i)) child2.set(i);
            } else {
                if (other.genes.get(i)) child1.set(i);
                if (genes.get(i))       child2.set(i);
            }
        }
        return List.of(
                new SimpleChromosome(child1, length),
                new SimpleChromosome(child2, length)
        );
    }

    @Override
    public void mutate() {
        for (int i = 0; i < length; i++) {
            if (rngHolder.nextDouble() < MUTATION_RATE) {
                genes.flip(i);
            }
        }
    }

    @Override
    public SimpleChromosome copy() {
        return new SimpleChromosome(genes, length);
    }

    // ---------- Для отладки и тестов ----------

    public int length() {
        return length;
    }

    public boolean get(int i) {
        return genes.get(i);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder(length);
        for (int i = 0; i < length; i++) {
            sb.append(genes.get(i) ? '1' : '0');
        }
        return sb.toString();
    }

    // ---------- Общий источник случайности ----------

    /**
     * Чтобы не тащить RandomGenerator через каждый метод,
     * держим статическую ссылку. В реальном коде лучше
     * внедрять через конструктор — здесь упрощение для примера.
     */
    private static RandomGenerator rngHolder =
            new java.util.Random(42);

    public static void setRandom(RandomGenerator rng) {
        rngHolder = rng;
    }
}
