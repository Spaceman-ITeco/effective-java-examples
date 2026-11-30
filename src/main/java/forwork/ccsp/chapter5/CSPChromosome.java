package forwork.ccsp.chapter5;

import java.util.*;
import java.util.random.RandomGenerator;

public class CSPChromosome<V, D> extends Chromosome<CSPChromosome<V, D>> {

    // Общий источник случайности для всех хромосом.
    // volatile — потому что можем захотеть использовать из разных потоков.
    private static volatile RandomGenerator rngHolder = new Random(42);

    /** Установить общий RNG. Вызывайте один раз перед запуском GA. */
    public static void setRandom(RandomGenerator rng) {
        if (rng == null) throw new NullPointerException("rng");
        rngHolder = rng;
    }

    private final CSP<V, D> csp;
    private final Map<V, D> assignment;

    /** Публичный конструктор: rng берётся из статического поля. */
    public CSPChromosome(CSP<V, D> csp) {
        this(csp, rngHolder);
    }

    /** Конструктор с явным rng — предпочтительный в реальном коде. */
    public CSPChromosome(CSP<V, D> csp, RandomGenerator rng) {
        this.csp = csp;
        this.assignment = new HashMap<>();
        for (V v : csp.variables()) {
            this.assignment.put(v, randomValue(v, rng));
        }
    }

    /** Внутренний конструктор для копий/детей. */
    private CSPChromosome(CSP<V, D> csp, Map<V, D> assignment) {
        this.csp = csp;
        this.assignment = new HashMap<>(assignment);
    }

    private D randomValue(V v, RandomGenerator rng) {
        List<D> domain = csp.domain(v);
        return domain.get(rng.nextInt(domain.size()));
    }

    // ---------- Остальные методы используют rngHolder ----------

    @Override
    public double fitness() {
        int satisfied = 0;
        for (Constraint<V, D> c : csp.constraints()) {
            if (c.isValid(assignment)) satisfied++;
        }
        return satisfied;
    }

    @Override
    public List<CSPChromosome<V, D>> crossover(CSPChromosome<V, D> other) {
        if (this.csp != other.csp) {
            throw new IllegalArgumentException("Родители из разных CSP");
        }
        RandomGenerator rng = rngHolder;

        Map<V, D> child1 = new HashMap<>();
        Map<V, D> child2 = new HashMap<>();
        for (V v : csp.variables()) {
            if (rng.nextBoolean()) {
                child1.put(v, this.assignment.get(v));
                child2.put(v, other.assignment.get(v));
            } else {
                child1.put(v, other.assignment.get(v));
                child2.put(v, this.assignment.get(v));
            }
        }
        return List.of(
                new CSPChromosome<>(csp, child1),
                new CSPChromosome<>(csp, child2)
        );
    }

    @Override
    public void mutate() {
        RandomGenerator rng = rngHolder;
        List<V> vars = csp.variables();
        V v = vars.get(rng.nextInt(vars.size()));
        assignment.put(v, randomValue(v, rng));
    }

    @Override
    public CSPChromosome<V, D> copy() {
        return new CSPChromosome<>(csp, assignment);
    }

    public Map<V, D> assignment() {
        return Collections.unmodifiableMap(assignment);
    }

    public int violations() {
        return csp.constraints().size() - (int) fitness();
    }

    @Override
    public String toString() {
        return assignment + " fitness=" + fitness() + "/" + csp.constraints().size();
    }
}