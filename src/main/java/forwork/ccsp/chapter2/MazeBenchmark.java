package forwork.ccsp.chapter2;

import java.util.*;
import java.util.stream.*;

public class MazeBenchmark {

    record Stats(double mean, double median, int min, int max, double std) {
        static Stats of(List<Integer> values) {
            List<Integer> sorted = new ArrayList<>(values);
            Collections.sort(sorted);
            int n = sorted.size();
            double mean = sorted.stream().mapToInt(Integer::intValue).average().orElse(0);
            double median = n % 2 == 1
                    ? sorted.get(n / 2)
                    : (sorted.get(n / 2 - 1) + sorted.get(n / 2)) / 2.0;
            double var = sorted.stream()
                    .mapToDouble(v -> (v - mean) * (v - mean))
                    .sum() / n;
            return new Stats(mean, median, sorted.get(0), sorted.get(n - 1), Math.sqrt(var));
        }

        @Override
        public String toString() {
            return String.format("среднее=%.1f, медиана=%.1f, мин=%d, макс=%d, σ=%.1f",
                    mean, median, min, max, std);
        }
    }

    public static void main(String[] args) {
        final int TRIALS = 100;
        final int ROWS = 10, COLS = 10;
        final double SPARSENESS = 0.2; // доля стен

        MazeLocation start = new MazeLocation(0, 0);
        MazeLocation goal  = new MazeLocation(ROWS - 1, COLS - 1);

        List<Integer> dfsStates  = new ArrayList<>(TRIALS);
        List<Integer> bfsStates  = new ArrayList<>(TRIALS);
        List<Integer> astarStates = new ArrayList<>(TRIALS);

        int dfsSolved = 0, bfsSolved = 0, astarSolved = 0;
        long dfsTime = 0, bfsTime = 0, astarTime = 0;

        for (int t = 0; t < TRIALS; t++) {
            Maze maze = new Maze(ROWS, COLS, start, goal, SPARSENESS);

            long s = System.nanoTime();
            SearchResult dfs = maze.dfs();
            dfsTime += System.nanoTime() - s;

            s = System.nanoTime();
            SearchResult bfs = maze.bfs();
            bfsTime += System.nanoTime() - s;

            s = System.nanoTime();
            SearchResult a = maze.astar();
            astarTime += System.nanoTime() - s;

            dfsStates.add(dfs.statesExplored());
            bfsStates.add(bfs.statesExplored());
            astarStates.add(a.statesExplored());

            if (!dfs.path().isEmpty())   dfsSolved++;
            if (!bfs.path().isEmpty())   bfsSolved++;
            if (!a.path().isEmpty())     astarSolved++;
        }

        System.out.println("=== 100 лабиринтов " + ROWS + "x" + COLS +
                ", доля стен = " + SPARSENESS + " ===%n".replace("%n", ""));

        System.out.printf("Решено лабиринтов: DFS=%d, BFS=%d, A*=%d%n",
                dfsSolved, bfsSolved, astarSolved);
        System.out.println();

        System.out.println("Просмотрено состояний:");
        System.out.println("  DFS : " + Stats.of(dfsStates));
        System.out.println("  BFS : " + Stats.of(bfsStates));
        System.out.println("  A*  : " + Stats.of(astarStates));
        System.out.println();

        System.out.println("Суммарное время (100 прогонов, мс):");
        System.out.printf("  DFS : %.2f%n", dfsTime  / 1_000_000.0);
        System.out.printf("  BFS : %.2f%n", bfsTime  / 1_000_000.0);
        System.out.printf("  A*  : %.2f%n", astarTime / 1_000_000.0);
    }
}
