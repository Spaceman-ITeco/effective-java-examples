package forwork.ccsp.chapter5;

import java.util.*;
import java.util.random.RandomGenerator;

public final class CSPSolver {

    private CSPSolver() {}

    /** Настройки запуска GA. */
    public record Options(
            int populationSize,
            int maxGenerations,
            double mutationRate,
            double eliteFraction,
            int tournamentSize,
            double bestPickProbability,
            long seed
    ) {
        public static Options defaults() {
            return new Options(
                    200,    // populationSize
                    500,    // maxGenerations
                    0.05,   // mutationRate
                    0.02,   // eliteFraction
                    5,      // tournamentSize
                    0.75,   // bestPickProbability
                    42L     // seed
            );
        }
    }

    /**
     * Универсальный решатель CSP через генетический алгоритм.
     *
     * @return назначение, при котором максимум ограничений выполнено.
     *         Если fitness == количеству ограничений — решение найдено точно.
     */
    public static <V, D> SolveResult<V, D> solve(CSP<V, D> csp, Options options) {
        RandomGenerator rng = new Random(options.seed());
        CSPChromosome.setRandom(rng); // общий RNG для SimpleChromosome-подобных вещей

        // 1. Начальная популяция
        List<CSPChromosome<V, D>> population = new ArrayList<>(options.populationSize());
        for (int i = 0; i < options.populationSize(); i++) {
            population.add(new CSPChromosome<>(csp, rng));
        }

        CSPChromosome<V, D> bestEver = null;

        // 2. Основной цикл
        for (int gen = 0; gen < options.maxGenerations(); gen++) {
            population.sort(Comparator.reverseOrder());

            CSPChromosome<V, D> best = population.get(0);
            if (bestEver == null || best.fitness() > bestEver.fitness()) {
                bestEver = best.copy();
            }

            // Нашли точное решение — выходим
            if (bestEver.fitness() == csp.constraints().size()) {
                return new SolveResult<>(bestEver.assignment(),
                        (int) bestEver.fitness(),
                        csp.constraints().size(),
                        gen, true);
            }

            // 3. Следующее поколение
            List<CSPChromosome<V, D>> nextGen = new ArrayList<>(options.populationSize());

            // Элитизм
            int elite = Math.max(1, (int) (options.populationSize() * options.eliteFraction()));
            for (int i = 0; i < elite && i < population.size(); i++) {
                nextGen.add(population.get(i).copy());
            }

            while (nextGen.size() < options.populationSize()) {
                CSPChromosome<V, D> p1 = tournament(population, options, rng);
                CSPChromosome<V, D> p2 = tournament(population, options, rng);

                List<CSPChromosome<V, D>> children = p1.crossover(p2);

                for (CSPChromosome<V, D> child : children) {
                    if (rng.nextDouble() < options.mutationRate()) {
                        child.mutate();
                    }
                    nextGen.add(child);
                    if (nextGen.size() >= options.populationSize()) break;
                }
            }
            population = nextGen;
        }

        // 4. Не сошлось идеально, но возвращаем лучшего
        population.sort(Comparator.reverseOrder());
        CSPChromosome<V, D> best = population.get(0);
        if (bestEver == null || best.fitness() > bestEver.fitness()) {
            bestEver = best.copy();
        }

        return new SolveResult<>(bestEver.assignment(),
                (int) bestEver.fitness(),
                csp.constraints().size(),
                options.maxGenerations(), false);
    }

    /** Результат работы решателя. */
    public record SolveResult<V, D>(
            Map<V, D> assignment,
            int satisfiedConstraints,
            int totalConstraints,
            int generationsUsed,
            boolean exact
    ) {
        @Override
        public String toString() {
            return String.format(
                    "%s%nВыполнено ограничений: %d/%d, поколений: %d%n%s",
                    assignment,
                    satisfiedConstraints,
                    totalConstraints,
                    generationsUsed,
                    exact ? "✅ Точное решение найдено" : "⚠️ Достигнут максимум поколений");
        }
    }

    // ---------- Расширенный турнирный отбор ----------

    private static <V, D> CSPChromosome<V, D> tournament(
            List<CSPChromosome<V, D>> population,
            Options options,
            RandomGenerator rng) {

        int k = Math.min(options.tournamentSize(), population.size());
        List<CSPChromosome<V, D>> contestants = new ArrayList<>(k);
        for (int i = 0; i < k; i++) {
            contestants.add(population.get(rng.nextInt(population.size())));
        }
        contestants.sort(Comparator.reverseOrder());

        // Геометрическое распределение по рангу
        double r = rng.nextDouble();
        double cumulative = 0;
        double remaining = 1.0;
        double p = options.bestPickProbability();

        for (CSPChromosome<V, D> c : contestants) {
            double probability = remaining * p;
            cumulative += probability;
            if (r < cumulative) return c;
            remaining *= (1 - p);
        }
        return contestants.get(contestants.size() - 1);
    }
}
