package forwork.ccsp.chapter5;

import org.junit.jupiter.api.Test;
import java.util.*;
import static org.junit.jupiter.api.Assertions.*;

class CSPChromosomeTest {

    /** Простое CSP: переменные X, Y, Z с доменами {1,2,3} и ограничением X != Y != Z. */
    private static CSP<String, Integer> buildCsp() {
        List<String> variables = List.of("X", "Y", "Z");
        CSP<String, Integer> csp = new CSP<>(variables);

        List<Integer> domain = List.of(1, 2, 3);
        for (String v : variables) {
            csp.addDomain(v, domain);
        }

        // Ограничение: X, Y, Z попарно различны
        csp.addConstraint(new AllDifferent(List.of("X", "Y")));
        csp.addConstraint(new AllDifferent(List.of("Y", "Z")));
        csp.addConstraint(new AllDifferent(List.of("X", "Z")));
        return csp;
    }

    /** Ограничение «все значения в группе разные». */
    static class AllDifferent extends Constraint<String, Integer> {
        AllDifferent(List<String> cells) {
            super(cells);
        }

        @Override
        public boolean isValid(Map<String, Integer> assignment) {
            Set<Integer> seen = new HashSet<>();
            for (String c : variables) {
                Integer v = assignment.get(c);
                if (v == null) continue;
                if (!seen.add(v)) return false;
            }
            return true;
        }
    }

    // ---------- Тесты ----------

    @Test
    void setRandomMakesResultsDeterministic() {
        CSP<String, Integer> csp = buildCsp();

        Random rng1 = new Random(123);
        Random rng2 = new Random(123);

        CSPChromosome.setRandom(rng1);
        CSPChromosome<String, Integer> a = new CSPChromosome<>(csp);
        String s1 = a.toString();

        CSPChromosome.setRandom(rng2);
        CSPChromosome<String, Integer> b = new CSPChromosome<>(csp);
        String s2 = b.toString();

        assertEquals(s1, s2, "Одинаковый seed ? одинаковая хромосома");
    }

    @Test
    void differentSeedsUsuallyGiveDifferentAssignments() {
        CSP<String, Integer> csp = buildCsp();

        CSPChromosome.setRandom(new Random(1));
        String s1 = new CSPChromosome<>(csp).toString();

        CSPChromosome.setRandom(new Random(2));
        String s2 = new CSPChromosome<>(csp).toString();

        assertNotEquals(s1, s2, "Разные seed ? как правило, разные хромосомы");
    }

    @Test
    void fitnessCountsSatisfiedConstraints() {
        CSP<String, Integer> csp = buildCsp();
        CSPChromosome.setRandom(new Random(42));

        CSPChromosome<String, Integer> c = new CSPChromosome<>(csp);
        double f = c.fitness();

        // Всего ограничений 3, фитнес в [0, 3]
        assertTrue(f >= 0 && f <= 3, "fitness=" + f);

        // Проверим фитнес вручную
        int expected = 0;
        Map<String, Integer> a = c.assignment();
        if (!a.get("X").equals(a.get("Y"))) expected++;
        if (!a.get("Y").equals(a.get("Z"))) expected++;
        if (!a.get("X").equals(a.get("Z"))) expected++;

        assertEquals(expected, (int) f);
    }

    @Test
    void crossoverPreservesAllVariables() {
        CSP<String, Integer> csp = buildCsp();
        CSPChromosome.setRandom(new Random(7));

        CSPChromosome<String, Integer> p1 = new CSPChromosome<>(csp);
        CSPChromosome<String, Integer> p2 = new CSPChromosome<>(csp);

        List<CSPChromosome<String, Integer>> kids = p1.crossover(p2);
        assertEquals(2, kids.size());

        for (CSPChromosome<String, Integer> kid : kids) {
            Map<String, Integer> a = kid.assignment();
            assertEquals(Set.of("X", "Y", "Z"), a.keySet());
            for (Integer v : a.values()) {
                assertTrue(v >= 1 && v <= 3);
            }
        }
    }

    @Test
    void mutationKeepsAssignmentValid() {
        CSP<String, Integer> csp = buildCsp();
        CSPChromosome.setRandom(new Random(11));

        CSPChromosome<String, Integer> c = new CSPChromosome<>(csp);
        c.mutate();

        Map<String, Integer> a = c.assignment();
        assertEquals(3, a.size());
        for (Integer v : a.values()) {
            assertTrue(List.of(1, 2, 3).contains(v));
        }
    }

    @Test
    void copyIsIndependent() {
        CSP<String, Integer> csp = buildCsp();
        CSPChromosome.setRandom(new Random(13));

        CSPChromosome<String, Integer> a = new CSPChromosome<>(csp);
        String before = a.toString();

        CSPChromosome<String, Integer> b = a.copy();
        b.mutate();

        // a не должна измениться
        assertEquals(before, a.toString());
    }
}