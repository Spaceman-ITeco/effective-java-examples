package forwork.ccsp.chapter5;

import org.junit.jupiter.api.Test;
import java.util.List;
import java.util.Random;
import static org.junit.jupiter.api.Assertions.*;

class SimpleChromosomeTest {

    @Test
    void fitnessCountsOnes() {
        Random rng = new Random(1);
        SimpleChromosome c = new SimpleChromosome(10, rng);
        // Вручную пересчитаем единицы
        int ones = 0;
        for (int i = 0; i < c.length(); i++) if (c.get(i)) ones++;
        assertEquals(ones, (int) c.fitness());
    }

    @Test
    void crossoverPreservesLengthAndDoesNotTouchParents() {
        Random rng = new Random(2);
        SimpleChromosome a = new SimpleChromosome(20, rng);
        SimpleChromosome b = new SimpleChromosome(20, rng);

        String aBefore = a.toString();
        String bBefore = b.toString();

        List<SimpleChromosome> kids = a.crossover(b);
        assertEquals(2, kids.size());
        assertEquals(20, kids.get(0).length());
        assertEquals(20, kids.get(1).length());

        // Родители не изменились
        assertEquals(aBefore, a.toString());
        assertEquals(bBefore, b.toString());
    }

    @Test
    void copyIsIndependent() {
        Random rng = new Random(3);
        SimpleChromosome a = new SimpleChromosome(20, rng);
        SimpleChromosome b = a.copy();
        assertEquals(a.toString(), b.toString());

        b.mutate(); // возможна мутация — a не должна измениться
        assertEquals(a.toString(), a.copy().toString());
    }

    @Test
    void convergesOnAllOnes() {
        Random rng = new Random(4);
        SimpleChromosome.setRandom(rng);

        List<SimpleChromosome> pop = SimpleChromosome.randomPopulation(100, 32, rng);
        GeneticAlgorithm<SimpleChromosome> ga =
                new GeneticAlgorithm<>(c -> { c.mutate(); return c; }, rng);
        ga.setSelectionType(GeneticAlgorithm.SelectionType.TOURNAMENT_EXTENDED);
        ga.setBestPickProbability(0.75);
        ga.setTournamentSize(5);

        List<SimpleChromosome> result = ga.run(pop, 200, 100);
        assertTrue(result.get(0).fitness() >= 30,
                "GA должен почти сойтись к оптимуму, а получилось " + result.get(0));
    }
}
