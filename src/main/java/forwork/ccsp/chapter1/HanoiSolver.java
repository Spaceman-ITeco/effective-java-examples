package forwork.ccsp.chapter1;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;

public class HanoiSolver {

    private static final long INF = Long.MAX_VALUE / 4;

    private final int pegs;
    private final int disks;
    private final List<ArrayDeque<Integer>> rods; // rods.get(i) Ч стек дисков на стержне i
    private final boolean verbose;
    private final long[][] table; // table[k][n] = минимум ходов дл€ k стержней и n дисков
    private long moves;

    public HanoiSolver(int pegs, int disks, boolean verbose) {
        if (pegs < 3) {
            throw new IllegalArgumentException("Ќужно минимум 3 стержн€");
        }
        if (disks < 0) {
            throw new IllegalArgumentException("„исло дисков не может быть отрицательным");
        }
        this.pegs = pegs;
        this.disks = disks;
        this.verbose = verbose;

        this.rods = new ArrayList<>(pegs);
        for (int i = 0; i < pegs; i++) {
            rods.add(new ArrayDeque<>());
        }
        //  ладЄм все диски на стержень 0: дно Ч самый большой диск
        for (int d = disks; d >= 1; d--) {
            rods.get(0).push(d);
        }

        this.table = computeTable(pegs, disks);
    }

    // ---------- DP: минимальное число ходов T(k, n) ----------
    private static long[][] computeTable(int K, int N) {
        long[][] T = new long[K + 1][N + 1];

        //  лассика: 3 стержн€, T(3, n) = 2^n - 1
        for (int n = 0; n <= N; n++) {
            T[3][n] = (n < 62) ? ((1L << n) - 1) : INF;
        }

        // Frame-Stewart дл€ k >= 4
        for (int k = 4; k <= K; k++) {
            T[k][0] = 0;
            for (int n = 1; n <= N; n++) {
                if (n == 1) {
                    T[k][n] = 1;
                    continue;
                }
                long best = INF;
                for (int r = 1; r < n; r++) {
                    long a = T[k][r];
                    long b = T[k - 1][n - r];
                    if (a >= INF / 2 || b >= INF / 2) continue;
                    long cost = 2 * a + b;
                    if (cost < best) best = cost;
                }
                T[k][n] = best;
            }
        }
        return T;
    }

    // ---------- –ешение ----------
    public long solve() {
        List<Integer> all = new ArrayList<>(pegs);
        for (int i = 0; i < pegs; i++) all.add(i);
        solve(disks, 0, pegs - 1, all);
        return moves;
    }

    /**
     * ѕеренести n дисков со стержн€ from на стержень to,
     * использу€ только стержни из списка available (он включает from и to).
     */
    private void solve(int n, int from, int to, List<Integer> available) {
        if (n == 0) return;
        if (n == 1) {
            moveDisk(from, to);
            return;
        }

        if (available.size() == 3) {
            //  лассический случай
            int aux = other(available, from, to);
            solve(n - 1, from, aux, available);
            moveDisk(from, to);
            solve(n - 1, aux, to, available);
            return;
        }

        // Frame-Stewart
        int inter = other(available, from, to);
        int r = chooseR(n, available.size());

        // Ўаг 1: r дисков с from на inter, использу€ все доступные стержни
        solve(r, from, inter, available);

        // Ўаг 2: n-r дисков с from на to, использу€ все стержни  –ќћ≈ inter
        List<Integer> withoutInter = new ArrayList<>(available);
        withoutInter.remove((Integer) inter);
        solve(n - r, from, to, withoutInter);

        // Ўаг 3: r дисков с inter на to, использу€ все доступные стержни
        solve(r, inter, to, available);
    }

    /** ќптимальное число Ђотложенныхї дисков r по таблице DP. */
    private int chooseR(int n, int k) {
        if (k == 3) return n - 1;
        long best = INF;
        int bestR = 1;
        for (int r = 1; r < n; r++) {
            long a = table[k][r];
            long b = table[k - 1][n - r];
            if (a >= INF / 2 || b >= INF / 2) continue;
            long cost = 2 * a + b;
            if (cost < best) {
                best = cost;
                bestR = r;
            }
        }
        return bestR;
    }

    private static int other(List<Integer> pegs, int a, int b) {
        for (int p : pegs) {
            if (p != a && p != b) return p;
        }
        throw new IllegalStateException("Ќе найден промежуточный стержень");
    }

    private void moveDisk(int from, int to) {
        int disk = rods.get(from).pop();
        ArrayDeque<Integer> dst = rods.get(to);
        if (!dst.isEmpty() && dst.peek() < disk) {
            throw new IllegalStateException(
                    "Ќекорректный ход: диск " + disk + " кладЄтс€ на " + dst.peek());
        }
        dst.push(disk);
        moves++;
        if (verbose) {
            System.out.printf("’од %d: диск %d с %d на %d%n", moves, disk, from, to);
        }
    }

    /** “екущее состо€ние стержней (голова очереди Ч верхушка стека). */
    public String state() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < pegs; i++) {
            sb.append(i).append(": ").append(rods.get(i)).append('\n');
        }
        return sb.toString();
    }

    public long optimalMoves() {
        return table[pegs][disks];
    }

    // ---------- ƒемонстраци€ ----------
    public static void main(String[] args) {
        int pegs = args.length > 0 ? Integer.parseInt(args[0]) : 4;
        int disks = args.length > 1 ? Integer.parseInt(args[1]) : 40;

        HanoiSolver solver = new HanoiSolver(pegs, disks, true);
        long total = solver.solve();

        System.out.println();
        System.out.println("‘инальное состо€ние:");
        System.out.print(solver.state());

        System.out.printf("—делано ходов:    %d%n", total);
        System.out.printf("ќптимум (DP):     %d%n", solver.optimalMoves());
    }
}