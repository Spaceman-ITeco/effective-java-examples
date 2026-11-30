package forwork.ccsp.chapter3;

import java.util.*;

public class WordGrid {

    private final int rows;
    private final int columns;
    private final char[][] grid;
    private final List<String> words;

    public WordGrid(int rows, int columns, List<String> words) {
        this.rows = rows;
        this.columns = columns;
        this.words = words;
        this.grid = new char[rows][columns];
        for (char[] r : grid) Arrays.fill(r, '.');
    }

    // ---------- Домен: все возможные размещения каждого слова ----------

    public Map<String, List<List<GridLocation>>> generateDomain() {
        Map<String, List<List<GridLocation>>> domains = new LinkedHashMap<>();
        for (String word : words) {
            List<List<GridLocation>> placements = new ArrayList<>();
            for (int r = 0; r < rows; r++) {
                for (int c = 0; c < columns; c++) {
                    for (GridLocation.Direction d : GridLocation.Direction.values()) {
                        List<GridLocation> cells = new ArrayList<>(word.length());
                        boolean fits = true;
                        for (int i = 0; i < word.length(); i++) {
                            int rr = r + d.deltaRow * i;
                            int cc = c + d.deltaColumn * i;
                            if (rr < 0 || cc < 0 || rr >= rows || cc >= columns) {
                                fits = false;
                                break;
                            }
                            cells.add(new GridLocation(rr, cc));
                        }
                        if (fits) placements.add(cells);
                    }
                }
            }
            domains.put(word, placements);
        }
        return domains;
    }

    // ---------- Заполнение сетки по готовому назначению ----------

    public void mark(Map<String, List<GridLocation>> assignment) {
        for (String word : words) {
            List<GridLocation> locs = assignment.get(word);
            if (locs == null) continue;
            for (int i = 0; i < locs.size(); i++) {
                GridLocation loc = locs.get(i);
                grid[loc.row][loc.column] = word.charAt(i);
            }
        }
    }

    public void print() {
        for (char[] r : grid) {
            for (char ch : r) System.out.print(ch + " ");
            System.out.println();
        }
        System.out.println();
    }

    // ---------- Демонстрация ----------

    public static void main(String[] args) {
        int rows = 10;
        int columns = 10;

        List<String> words = List.of(
                "CAT", "CAR", "DOG", "CARD",
                "ART", "RAT", "TAR", "CODE",
                "DOT", "CART"
        );

        WordGrid wordGrid = new WordGrid(rows, columns, words);

        Map<String, List<List<GridLocation>>> domains = wordGrid.generateDomain();

        // Диагностика: сколько размещений у каждого слова
        System.out.println("Возможных размещений по словам:");
        for (String w : words) {
            System.out.printf("  %-6s -> %d%n", w, domains.get(w).size());
        }
        System.out.println();

        // CSP: переменные — слова, домены — placements, ограничение — WordSearchConstraint
        CSP<String, List<GridLocation>> csp = new CSP<>(words);
        csp.addVariableDomains(domains);
        csp.addConstraint(new WordSearchConstraint(words));

        Optional<Map<String, List<GridLocation>>> solution = csp.backtrackingSearch();

        if (solution.isEmpty()) {
            System.out.println("Решение не найдено");
            return;
        }

        wordGrid.mark(solution.get());
        System.out.println("Найденная сетка:");
        wordGrid.print();

        System.out.println("Размещения:");
        for (String w : words) {
            System.out.printf("  %-6s -> %s%n", w, solution.get().get(w));
        }
    }
}