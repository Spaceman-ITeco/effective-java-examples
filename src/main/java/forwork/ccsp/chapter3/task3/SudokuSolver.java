package forwork.ccsp.chapter3.task3;

import java.util.*;

public class SudokuSolver {

    public static final int SIZE = 9;
    public static final int BOX = 3;

    private final List<SudokuLocation> locations = new ArrayList<>();
    private final Map<SudokuLocation, List<Integer>> initialDomains = new HashMap<>();
    private Map<SudokuLocation, Integer> solution;

    /**
     * board[row][col] — цифра 1..9 или 0 для пустой клетки.
     */
    public SudokuSolver(int[][] board) {
        // 1. Переменные и домены
        List<Integer> all = List.of(1, 2, 3, 4, 5, 6, 7, 8, 9);
        for (int r = 0; r < SIZE; r++) {
            for (int c = 0; c < SIZE; c++) {
                SudokuLocation loc = new SudokuLocation(r, c);
                locations.add(loc);
                int v = board[r][c];
                if (v == 0) {
                    initialDomains.put(loc, new ArrayList<>(all));
                } else {
                    initialDomains.put(loc, List.of(v));
                }
            }
        }
    }

    public boolean solve() {
        CSP<SudokuLocation, Integer> csp = new CSP<>(locations);
        initialDomains.forEach(csp::addDomain);

        // 2. Ограничения: 9 строк + 9 столбцов + 9 блоков
        for (int r = 0; r < SIZE; r++) {
            csp.addConstraint(new SudokuConstraint(rowCells(r)));
        }
        for (int c = 0; c < SIZE; c++) {
            csp.addConstraint(new SudokuConstraint(columnCells(c)));
        }
        for (int br = 0; br < SIZE; br += BOX) {
            for (int bc = 0; bc < SIZE; bc += BOX) {
                csp.addConstraint(new SudokuConstraint(boxCells(br, bc)));
            }
        }

        Optional<Map<SudokuLocation, Integer>> result = csp.solve();
        if (result.isEmpty()) return false;
        this.solution = result.get();
        return true;
    }

    private List<SudokuLocation> rowCells(int r) {
        List<SudokuLocation> cells = new ArrayList<>(SIZE);
        for (int c = 0; c < SIZE; c++) cells.add(new SudokuLocation(r, c));
        return cells;
    }

    private List<SudokuLocation> columnCells(int c) {
        List<SudokuLocation> cells = new ArrayList<>(SIZE);
        for (int r = 0; r < SIZE; r++) cells.add(new SudokuLocation(r, c));
        return cells;
    }

    private List<SudokuLocation> boxCells(int topRow, int leftCol) {
        List<SudokuLocation> cells = new ArrayList<>(SIZE);
        for (int r = topRow; r < topRow + BOX; r++) {
            for (int c = leftCol; c < leftCol + BOX; c++) {
                cells.add(new SudokuLocation(r, c));
            }
        }
        return cells;
    }

    // ---------- Печать ----------

    public void print() {
        if (solution == null) {
            System.out.println("Решение не найдено");
            return;
        }
        for (int r = 0; r < SIZE; r++) {
            if (r % BOX == 0 && r != 0) System.out.println("------+-------+------");
            for (int c = 0; c < SIZE; c++) {
                if (c % BOX == 0 && c != 0) System.out.print("| ");
                Integer v = solution.get(new SudokuLocation(r, c));
                System.out.print(v + " ");
            }
            System.out.println();
        }
    }

    // ---------- Демонстрация ----------

    public static void main(String[] args) {
        int[][] puzzle = {
                {5, 3, 0,  0, 7, 0,  0, 0, 0},
                {6, 0, 0,  1, 9, 5,  0, 0, 0},
                {0, 9, 8,  0, 0, 0,  0, 6, 0},

                {8, 0, 0,  0, 6, 0,  0, 0, 3},
                {4, 0, 0,  8, 0, 3,  0, 0, 1},
                {7, 0, 0,  0, 2, 0,  0, 0, 6},

                {0, 6, 0,  0, 0, 0,  2, 8, 0},
                {0, 0, 0,  4, 1, 9,  0, 0, 5},
                {0, 0, 0,  0, 8, 0,  0, 7, 9}
        };

        SudokuSolver solver = new SudokuSolver(puzzle);
        long start = System.nanoTime();
        boolean ok = solver.solve();
        long elapsed = System.nanoTime() - start;

        if (ok) {
            System.out.println("Решение:");
            solver.print();
            System.out.printf("Время: %.2f мс%n", elapsed / 1_000_000.0);
        } else {
            System.out.println("Решения нет");
        }
    }
}
