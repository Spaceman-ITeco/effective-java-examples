package forwork.ccsp.chapter5;

import java.util.*;
import java.util.function.Function;
import java.util.random.RandomGenerator;

public class GeneticAlgorithm<C extends Chromosome<C>> {

    public enum SelectionType {
        ROULETTE,
        TOURNAMENT,
        TOURNAMENT_EXTENDED
    }

    private final Function<C, C> mutate;
    private final RandomGenerator rng;

    /** Вероятность мутации. */
    private double mutationChance = 0.1;

    /** Вероятность выбрать 1-ю хромосому в расширенном турнире. */
    private double pBest = 0.75;

    /** Размер турнира. */
    private int tournamentSize = 5;

    private SelectionType selectionType = SelectionType.TOURNAMENT_EXTENDED;

    public GeneticAlgorithm(Function<C, C> mutate, RandomGenerator rng) {
        this.mutate = mutate;
        this.rng = rng;
    }

    // ---------- Настройки ----------

    public void setMutationChance(double chance) {
        if (chance < 0 || chance > 1) throw new IllegalArgumentException();
        this.mutationChance = chance;
    }

    public void setBestPickProbability(double p) {
        if (p <= 0 || p > 1) throw new IllegalArgumentException("p in (0, 1]");
        this.pBest = p;
    }

    public void setTournamentSize(int k) {
        if (k < 1) throw new IllegalArgumentException("k >= 1");
        this.tournamentSize = k;
    }

    public void setSelectionType(SelectionType type) {
        this.selectionType = Objects.requireNonNull(type);
    }

    // ---------- Основной цикл ----------

    public List<C> run(List<C> population,
                       int maxGenerations,
                       int populationSize) {

        List<C> pop = new ArrayList<>(population);

        for (int gen = 0; gen < maxGenerations; gen++) {
            pop.sort(Comparator.reverseOrder()); // Chromosome implements Comparable

            if (gen == maxGenerations - 1) return pop;

            List<C> nextGen = new ArrayList<>(populationSize);

            // Элитизм: лучшие 2 % переходят без изменений
            int elite = Math.max(1, populationSize / 50);
            for (int i = 0; i < elite && i < pop.size(); i++) {
                nextGen.add(pop.get(i));
            }

            while (nextGen.size() < populationSize) {
                C parent1 = select(pop);
                C parent2 = select(pop);

                // В книге crossover принимает ДРУГУЮ хромосому
                List<C> children = parent1.crossover(parent2);

                for (C child : children) {
                    if (rng.nextDouble() < mutationChance) {
                        C mutated = mutate.apply(child);
                        nextGen.add(mutated);
                    } else {
                        nextGen.add(child);
                    }
                    if (nextGen.size() >= populationSize) break;
                }
            }
            pop = nextGen;
        }
        return pop;
    }

    // ---------- Отбор ----------

    private C select(List<C> sortedPop) {
        return switch (selectionType) {
            case ROULETTE            -> roulette(sortedPop);
            case TOURNAMENT          -> tournament(sortedPop, false);
            case TOURNAMENT_EXTENDED -> tournament(sortedPop, true);
        };
    }

    private C tournament(List<C> population, boolean extended) {
        int k = Math.min(tournamentSize, population.size());

        // 1. Случайно тянем k участников (с возможными повторами)
        List<C> contestants = new ArrayList<>(k);
        for (int i = 0; i < k; i++) {
            contestants.add(population.get(rng.nextInt(population.size())));
        }

        // 2. Сортируем по убыванию приспособленности
        contestants.sort(Comparator.reverseOrder());

        // 3. Классический турнир — всегда лучший
        if (!extended) return contestants.get(0);

        // 4. Расширенный — геометрическое распределение по рангу
        return pickByGeometricRank(contestants);
    }

    private C pickByGeometricRank(List<C> sortedDesc) {
        double r = rng.nextDouble();
        double cumulative = 0.0;
        double remaining  = 1.0;

        for (C c : sortedDesc) {
            double probability = remaining * pBest;
            cumulative += probability;
            if (r < cumulative) return c;
            remaining *= (1 - pBest);
        }
        return sortedDesc.get(sortedDesc.size() - 1);
    }

    private C roulette(List<C> population) {
        double total = 0;
        for (C c : population) total += c.fitness();
        double slice = rng.nextDouble() * total;
        double running = 0;
        for (C c : population) {
            running += c.fitness();
            if (running >= slice) return c;
        }
        return population.get(population.size() - 1);
    }

    public static void main(String[] args){
        Random rng = new Random(42);
        SimpleChromosome.setRandom(rng);

        int popSize = 100;
        int genes   = 32;
        int gens    = 200;

        List<SimpleChromosome> initial =
                SimpleChromosome.randomPopulation(popSize, genes, rng);

        GeneticAlgorithm<SimpleChromosome> ga =
                new GeneticAlgorithm<>(c -> { c.mutate(); return c; }, rng);
        ga.setMutationChance(0.1);
        ga.setBestPickProbability(0.75);
        ga.setTournamentSize(5);
        ga.setSelectionType(GeneticAlgorithm.SelectionType.TOURNAMENT_EXTENDED);

        List<SimpleChromosome> result = ga.run(initial, gens, popSize);

        SimpleChromosome best = result.get(0);
        System.out.println("Лучшая хромосома: " + best);
        System.out.println("Фитнес: " + best.fitness() + " / " + genes);
        System.out.println("Все единицы? " + (best.fitness() == genes));
    }
}