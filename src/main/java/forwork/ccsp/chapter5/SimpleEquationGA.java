package forwork.ccsp.chapter5;

import java.util.*;
import java.util.random.RandomGenerator;

public class SimpleEquationGA {

    public static void main(String[] args) {
        RandomGenerator rng = new Random(42);

        int populationSize = 50;
        int generations    = 100;

        // 1. Начальная популяция
        List<BitString> population = new ArrayList<>(populationSize);
        for (int i = 0; i < populationSize; i++) {
            population.add(SimpleEquation.randomInstance(rng));
        }

        // 2. GA из предыдущих разделов
        GeneticAlgorithm<BitString> ga =
                new GeneticAlgorithm<>(bs -> { bs.mutate(); return bs; }, rng);
        ga.setMutationChance(0.1);
        ga.setBestPickProbability(0.75);
        ga.setTournamentSize(5);
        ga.setSelectionType(GeneticAlgorithm.SelectionType.TOURNAMENT_EXTENDED);

        List<BitString> result = ga.run(population, generations, populationSize);

        // 3. Лучший результат
        BitString best = result.get(0);
        System.out.println("Лучшая хромосома: " + best);
        System.out.println(SimpleEquation.describe(best));
        System.out.println("Аналитический максимум: x=3, y=2 → f=13.0");
        System.out.println("Оптимум найден: " + (best.fitness() == 13.0));
    }
}
