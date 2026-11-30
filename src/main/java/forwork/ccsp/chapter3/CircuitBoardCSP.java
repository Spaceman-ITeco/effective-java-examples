package forwork.ccsp.chapter3;

import java.util.*;

/**
 * Задача размещения прямоугольных микросхем на прямоугольной плате.
 * Решается тем же способом, что и поиск слов: backtracking CSP.
 */
public class CircuitBoardCSP {

    /** Размещение: верхний левый угол + размеры (уже с учётом поворота). */
    record Placement(int row, int col, int h, int w) {}

    /** Микросхема — переменная задачи. */
    static class Chip {
        final String name;
        final int w;            // ширина (столбцы)
        final int h;            // высота (строки)
        Placement placed;       // null, пока не размещена

        Chip(String name, int w, int h) {
            this.name = name;
            this.w = w;
            this.h = h;
        }

        /** Возможные ориентации чипа: как есть и повёрнутый на 90°. */
        List<int[]> orientations() {
            if (w == h) return List.of(new int[]{h, w});
            return List.of(new int[]{h, w}, new int[]{w, h});
        }

        @Override public String toString() {
            return name + " (" + w + "x" + h + ")";
        }
    }

    private final int rows, cols;
    private final char[][] board;      // '.' — пусто, иначе — первая буква имени чипа
    private final List<Chip> chips;
    private int placementsTried;

    public CircuitBoardCSP(int rows, int cols, List<Chip> chips) {
        this.rows = rows;
        this.cols = cols;
        this.chips = chips;
        this.board = new char[rows][cols];
        for (char[] r : board) Arrays.fill(r, '.');
    }

    // ---------- Проверка и установка/снятие чипа ----------

    private boolean canPlace(int r, int c, int h, int w) {
        if (r < 0 || c < 0 || r + h > rows || c + w > cols) return false;
        for (int i = r; i < r + h; i++)
            for (int j = c; j < c + w; j++)
                if (board[i][j] != '.') return false;
        return true;
    }

    private void put(Chip ch, Placement p) {
        for (int i = p.row(); i < p.row() + p.h(); i++)
            for (int j = p.col(); j < p.col() + p.w(); j++)
                board[i][j] = ch.name.charAt(0);
        ch.placed = p;
    }

    private void remove(Chip ch) {
        Placement p = ch.placed;
        for (int i = p.row(); i < p.row() + p.h(); i++)
            for (int j = p.col(); j < p.col() + p.w(); j++)
                board[i][j] = '.';
        ch.placed = null;
    }

    // ---------- Домен: все допустимые позиции для чипа ----------

    private List<Placement> domain(Chip ch) {
        List<Placement> result = new ArrayList<>();
        for (int[] o : ch.orientations()) {
            int h = o[0], w = o[1];
            for (int r = 0; r + h <= rows; r++) {
                for (int c = 0; c + w <= cols; c++) {
                    if (canPlace(r, c, h, w)) {
                        result.add(new Placement(r, c, h, w));
                    }
                }
            }
        }
        return result;
    }

    // ---------- Backtracking с эвристикой MRV ----------

    public boolean solve() {
        placementsTried = 0;
        return backtrack();
    }

    private boolean backtrack() {
        // MRV (minimum remaining values): берём чип с самым маленьким доменом.
        Chip chosen = null;
        List<Placement> chosenDomain = null;

        for (Chip ch : chips) {
            if (ch.placed != null) continue;
            List<Placement> d = domain(ch);
            if (d.isEmpty()) return false;             // тупик — откат
            if (chosenDomain == null || d.size() < chosenDomain.size()) {
                chosen = ch;
                chosenDomain = d;
                if (d.size() == 1) break;              // меньше не бывает
            }
        }

        if (chosen == null) return true;               // все чипы размещены

        for (Placement p : chosenDomain) {
            put(chosen, p);
            placementsTried++;
            if (backtrack()) return true;
            remove(chosen);                            // откат
        }
        return false;
    }

    // ---------- Печать ----------

    public void printSolution() {
        for (char[] row : board) System.out.println(new String(row));
        System.out.println();
        for (Chip ch : chips) {
            System.out.printf("  %-12s -> %s%n", ch, ch.placed);
        }
        System.out.println("Сделано попыток размещения: " + placementsTried);
    }

    // ---------- Демонстрация ----------

    public static void main(String[] args) {
        List<Chip> chips = new ArrayList<>(List.of(
                new Chip("A", 3, 2),
                new Chip("B", 2, 2),
                new Chip("C", 2, 3),
                new Chip("D", 1, 5),
                new Chip("E", 4, 2),
                new Chip("F", 2, 2),
                new Chip("G", 3, 1),
                new Chip("H", 3, 3),
                new Chip("I", 2, 1)
        ));

        int totalArea = chips.stream().mapToInt(c -> c.w * c.h).sum();
        System.out.println("Плата 9x9 = " + (9 * 9) + " клеток, площадь чипов = " + totalArea);
        System.out.println();

        CircuitBoardCSP board = new CircuitBoardCSP(9, 9, chips);
        if (board.solve()) {
            System.out.println("Решение найдено:");
            board.printSolution();
        } else {
            System.out.println("Разместить все чипы невозможно");
        }
    }
}
