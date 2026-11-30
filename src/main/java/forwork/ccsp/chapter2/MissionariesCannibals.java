package forwork.ccsp.chapter2;

import java.util.*;

public class MissionariesCannibals {

    /** Состояние: сколько людей на исходном берегу и где лодка. */
    record State(int mLeft, int cLeft, boolean boatLeft) {}

    /** Ход: сколько миссионеров и каннибалов едет и в какую сторону. */
    record Move(int m, int c, boolean leftToRight) {}

    /** Решение: последовательность ходов, начиная от стартового состояния. */
    record Solution(List<Move> moves, int statesExplored) {}

    private final int total;      // N: всего миссионеров и столько же каннибалов
    private final int capacity;   // B: вместимость лодки

    public MissionariesCannibals(int total, int capacity) {
        if (total < 1)     throw new IllegalArgumentException("N >= 1");
        if (capacity < 2)  throw new IllegalArgumentException("вместимость >= 2");
        this.total = total;
        this.capacity = capacity;
    }

    // ---------- Проверка допустимости состояния ----------

    /**
     * На каждом берегу: если миссионеров > 0, каннибалов не должно быть больше.
     * Иначе каннибалы «съедят» миссионеров.
     */
    private boolean isValid(int mLeft, int cLeft) {
        int mRight = total - mLeft;
        int cRight = total - cLeft;

        if (mLeft < 0 || cLeft < 0 || mLeft > total || cLeft > total) return false;

        boolean leftOk  = (mLeft == 0)  || (mLeft  >= cLeft);
        boolean rightOk = (mRight == 0) || (mRight >= cRight);
        return leftOk && rightOk;
    }

    // ---------- Возможные ходы из состояния ----------

    private List<Move> successors(State s) {
        List<Move> result = new ArrayList<>();
        int mRight = total - s.mLeft();
        int cRight = total - s.cLeft();

        // Перебираем все комбинации (m, c), m + c в [1, capacity]
        for (int m = 0; m <= capacity; m++) {
            for (int c = 0; c <= capacity - m; c++) {
                if (m + c == 0) continue;      // пустая лодка запрещена
                if (m + c > capacity) continue;

                if (s.boatLeft()) {
                    // Лодка слева -> плывёт вправо
                    int nm = s.mLeft() - m;
                    int nc = s.cLeft() - c;
                    if (m <= s.mLeft() && c <= s.cLeft() && isValid(nm, nc)) {
                        result.add(new Move(m, c, true));
                    }
                } else {
                    // Лодка справа -> плывёт влево
                    if (m <= mRight && c <= cRight) {
                        int nm = s.mLeft() + m;
                        int nc = s.cLeft() + c;
                        if (isValid(nm, nc)) {
                            result.add(new Move(m, c, false));
                        }
                    }
                }
            }
        }
        return result;
    }

    private State apply(State s, Move mv) {
        if (mv.leftToRight()) {
            return new State(s.mLeft() - mv.m(), s.cLeft() - mv.c(), false);
        } else {
            return new State(s.mLeft() + mv.m(), s.cLeft() + mv.c(), true);
        }
    }

    // ---------- BFS ----------

    public Optional<Solution> solve() {
        State start = new State(total, total, true);
        State goal  = new State(0, 0, false);

        if (!isValid(start.mLeft(), start.cLeft())) {
            return Optional.empty();          // само стартовое состояние плохое
        }

        Map<State, Move>   cameFrom = new HashMap<>();
        Map<State, State>  parent   = new HashMap<>();
        Deque<State>       queue    = new ArrayDeque<>();
        Set<State>         visited  = new HashSet<>();

        queue.offer(start);
        visited.add(start);
        int explored = 0;

        while (!queue.isEmpty()) {
            State cur = queue.poll();
            explored++;

            if (cur.equals(goal)) {
                return Optional.of(new Solution(reconstruct(cur, parent, cameFrom), explored));
            }

            for (Move mv : successors(cur)) {
                State next = apply(cur, mv);
                if (visited.add(next)) {
                    parent.put(next, cur);
                    cameFrom.put(next, mv);
                    queue.offer(next);
                }
            }
        }
        return Optional.empty();              // решения нет
    }

    private List<Move> reconstruct(State goal,
                                   Map<State, State> parent,
                                   Map<State, Move> cameFrom) {
        LinkedList<Move> path = new LinkedList<>();
        State cur = goal;
        while (parent.containsKey(cur)) {
            path.addFirst(cameFrom.get(cur));
            cur = parent.get(cur);
        }
        return path;
    }

    // ---------- Печать ----------

    public void printSolution(Optional<Solution> opt) {
        if (opt.isEmpty()) {
            System.out.printf("N=%d, лодка=%d: решения нет%n", total, capacity);
            return;
        }
        Solution s = opt.get();
        System.out.printf("N=%d, вместимость лодки=%d: %d переправ, просмотрено состояний: %d%n",
                total, capacity, s.moves().size(), s.statesExplored());

        State cur = new State(total, total, true);
        int step = 1;
        for (Move mv : s.moves()) {
            String dir = mv.leftToRight() ? "->" : "<-";
            System.out.printf("  %2d. %s  миссионеров=%d, каннибалов=%d%n",
                    step++, dir, mv.m(), mv.c());
            cur = apply(cur, mv);
        }
        System.out.println();
    }

    // ---------- Демонстрация ----------

    public static void main(String[] args) {
        System.out.println("=== Классический случай: N=3, лодка вмещает 2 ===");
        new MissionariesCannibals(3, 2).printSolution(
                new MissionariesCannibals(3, 2).solve());

        System.out.println("=== Разное N при вместимости лодки 2 ===");
        for (int n = 1; n <= 6; n++) {
            MissionariesCannibals mc = new MissionariesCannibals(n, 2);
            mc.printSolution(mc.solve());
        }

        System.out.println("=== N=5 и разные вместимости лодки ===");
        for (int b = 2; b <= 5; b++) {
            MissionariesCannibals mc = new MissionariesCannibals(5, b);
            Optional<Solution> sol = mc.solve();
            if (sol.isPresent()) {
                System.out.printf("N=5, лодка=%d: %d переправ, состояний: %d%n",
                        b, sol.get().moves().size(), sol.get().statesExplored());
            } else {
                System.out.printf("N=5, лодка=%d: решения нет%n", b);
            }
        }

        System.out.println();
        System.out.println("=== Таблица: минимальное число переправ ===");
        System.out.printf("%-6s", "N\\B");
        for (int b = 2; b <= 6; b++) System.out.printf("%-8d", b);
        System.out.println();

        for (int n = 1; n <= 10; n++) {
            System.out.printf("%-6d", n);
            for (int b = 2; b <= 6; b++) {
                Optional<Solution> sol = new MissionariesCannibals(n, b).solve();
                String cell = sol.map(s -> String.valueOf(s.moves().size())).orElse("—");
                System.out.printf("%-8s", cell);
            }
            System.out.println();
        }
    }
}
