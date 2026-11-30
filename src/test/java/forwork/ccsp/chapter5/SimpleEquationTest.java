package forwork.ccsp.chapter5;

import org.junit.jupiter.api.Test;
import java.util.Random;
import static org.junit.jupiter.api.Assertions.*;

class SimpleEquationTest {

    @Test
    void encodingAndDecodingRoundTrip() {
        Random rng = new Random(1);
        BitString bs = SimpleEquation.randomInstance(rng);
        int x = SimpleEquation.x(bs);
        int y = SimpleEquation.y(bs);
        assertTrue(x >= 0 && x < 16);
        assertTrue(y >= 0 && y < 16);
    }

    @Test
    void fitnessMatchesFormula() {
        Random rng = new Random(2);
        BitString bs = SimpleEquation.randomInstance(rng);
        int x = SimpleEquation.x(bs);
        int y = SimpleEquation.y(bs);
        assertEquals(6*x - x*x + 4*y - y*y, bs.fitness(), 1e-9);
    }

    @Test
    void analyticalOptimumAtThreeAndTwo() {
        // Ручная проверка, что (3,2) действительно даёт 13
        int x = 3, y = 2;
        assertEquals(13.0, 6*x - x*x + 4*y - y*y);
    }

    @Test
    void gaFindsOptimum() {
        Random rng = new Random(42);
        var population = new java.util.ArrayList<BitString>();
        for (int i = 0; i < 50; i++) population.add(SimpleEquation.randomInstance(rng));

        GeneticAlgorithm<BitString> ga =
                new GeneticAlgorithm<>(bs -> { bs.mutate(); return bs; }, rng);
        ga.setSelectionType(GeneticAlgorithm.SelectionType.TOURNAMENT_EXTENDED);
        ga.setBestPickProbability(0.75);
        ga.setTournamentSize(5);

        var result = ga.run(population, 100, 50);
        BitString best = result.get(0);
        assertEquals(13.0, best.fitness(), 1e-9);
        assertEquals(3, SimpleEquation.x(best));
        assertEquals(2, SimpleEquation.y(best));
    }
}
