package forwork.ccsp.chapter5;

import java.util.*;

public class Sudoku4x4 {

    /** Ограничение «все значения в группе разные». */
    static class AllDifferent extends Constraint<String, Integer> {
        AllDifferent(List<String> cells) { super(cells); }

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

    public static void main(String[] args) {
        // Переменные: c00..c33
        List<String> vars = new ArrayList<>();
        for (int r = 0; r < 4; r++)
            for (int c = 0; c < 4; c++)
                vars.add("c" + r + c);

        CSP<String, Integer> csp = new CSP<>(vars);

        // Домены: для предзаполненных клеток — одна цифра, иначе 1..4
        Map<String, Integer> fixed = Map.of(
                "c00", 1, "c11", 3, "c22", 2, "c33", 4
        );
        List<Integer> all = List.of(1, 2, 3, 4);
        for (String v : vars) {
            if (fixed.containsKey(v)) csp.addDomain(v, List.of(fixed.get(v)));
            else                      csp.addDomain(v, all);
        }

        // Ограничения: строки
        for (int r = 0; r < 4; r++) {
            List<String> row = new ArrayList<>();
            for (int c = 0; c < 4; c++) row.add("c" + r + c);
            csp.addConstraint(new AllDifferent(row));
        }
        // Ограничения: столбцы
        for (int c = 0; c < 4; c++) {
            List<String> col = new ArrayList<>();
            for (int r = 0; r < 4; r++) col.add("c" + r + c);
            csp.addConstraint(new AllDifferent(col));
        }
        // Ограничения: блоки 2×2
        for (int br = 0; br < 4; br += 2) {
            for (int bc = 0; bc < 4; bc += 2) {
                List<String> box = new ArrayList<>();
                for (int r = br; r < br + 2; r++)
                    for (int c = bc; c < bc + 2; c++)
                        box.add("c" + r + c);
                csp.addConstraint(new AllDifferent(box));
            }
        }

        // Запуск GA
        CSPSolver.Options opts = new CSPSolver.Options(
                200,   // populationSize
                1000,  // maxGenerations
                0.05,  // mutationRate
                0.02,  // eliteFraction
                5,     // tournamentSize
                0.75,  // bestPickProbability
                42L
        );

        CSPSolver.SolveResult<String, Integer> result = CSPSolver.solve(csp, opts);

        System.out.println(result);
        System.out.println();

        // Печатаем сетку
        for (int r = 0; r < 4; r++) {
            for (int c = 0; c < 4; c++) {
                System.out.print(result.assignment().get("c" + r + c) + " ");
            }
            System.out.println();
        }
    }
}
