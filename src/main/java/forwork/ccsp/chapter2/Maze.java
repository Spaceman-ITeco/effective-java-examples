package forwork.ccsp.chapter2;

import java.util.*;
import java.util.function.Function;

public class Maze {
    public final int rows;
    public final int columns;
    private final MazeLocation start;
    private final MazeLocation goal;
    private final boolean[][] grid; // true = стена

    public Maze(int rows, int columns, MazeLocation start, MazeLocation goal,
                double sparseness) {
        this.rows = rows;
        this.columns = columns;
        this.start = start;
        this.goal = goal;
        this.grid = new boolean[rows][columns];

        Random rnd = new Random();
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < columns; c++) {
                grid[r][c] = rnd.nextDouble() < sparseness;
            }
        }
        // Гарантируем, что старт и цель свободны
        grid[start.row()][start.column()] = false;
        grid[goal.row()][goal.column()]   = false;
    }

    public boolean isGoal(MazeLocation ml) {
        return ml.equals(goal);
    }

    /** Соседи без стен, в порядке: низ, право, верх, лево. */
    public List<MazeLocation> successors(MazeLocation ml) {
        List<MazeLocation> result = new ArrayList<>(4);
        int r = ml.row(), c = ml.column();

        if (r + 1 < rows    && !grid[r + 1][c]) result.add(new MazeLocation(r + 1, c));
        if (c + 1 < columns && !grid[r][c + 1]) result.add(new MazeLocation(r, c + 1));
        if (r - 1 >= 0      && !grid[r - 1][c]) result.add(new MazeLocation(r - 1, c));
        if (c - 1 >= 0      && !grid[r][c - 1]) result.add(new MazeLocation(r, c - 1));
        return result;
    }

    private static List<MazeLocation> nodeToPath(Node<MazeLocation> node) {
        LinkedList<MazeLocation> path = new LinkedList<>();
        Node<MazeLocation> current = node;
        while (current != null) {
            path.addFirst(current.state);
            current = current.parent;
        }
        return path;
    }

    // ---------- DFS со счётчиком ----------
    public SearchResult dfs() {
        Deque<Node<MazeLocation>> frontier = new ArrayDeque<>();
        Set<MazeLocation> explored = new HashSet<>();
        int exploredCount = 0;

        frontier.push(new Node<>(start, null));

        while (!frontier.isEmpty()) {
            Node<MazeLocation> current = frontier.pop();
            if (explored.contains(current.state)) continue;
            explored.add(current.state);
            exploredCount++;

            if (isGoal(current.state)) {
                return new SearchResult(nodeToPath(current), exploredCount);
            }
            for (MazeLocation s : successors(current.state)) {
                if (!explored.contains(s)) {
                    frontier.push(new Node<>(s, current));
                }
            }
        }
        return SearchResult.empty(exploredCount);
    }

    // ---------- BFS со счётчиком ----------
    public SearchResult bfs() {
        Deque<Node<MazeLocation>> frontier = new ArrayDeque<>();
        Set<MazeLocation> explored = new HashSet<>();
        int exploredCount = 0;

        frontier.offer(new Node<>(start, null));

        while (!frontier.isEmpty()) {
            Node<MazeLocation> current = frontier.poll();
            if (explored.contains(current.state)) continue;
            explored.add(current.state);
            exploredCount++;

            if (isGoal(current.state)) {
                return new SearchResult(nodeToPath(current), exploredCount);
            }
            for (MazeLocation s : successors(current.state)) {
                if (!explored.contains(s)) {
                    frontier.offer(new Node<>(s, current));
                }
            }
        }
        return SearchResult.empty(exploredCount);
    }

    // ---------- A* со счётчиком ----------
    public SearchResult astar() {
        // Manhattan distance
        Function<MazeLocation, Double> heuristic = ml ->
                (double) (Math.abs(ml.row() - goal.row())
                        + Math.abs(ml.column() - goal.column()));

        record ANode(MazeLocation loc, double g, double f, ANode parent) {}

        PriorityQueue<ANode> frontier =
                new PriorityQueue<>(Comparator.comparingDouble(ANode::f));
        Map<MazeLocation, Double> explored = new HashMap<>();
        int exploredCount = 0;

        frontier.offer(new ANode(start, 0, heuristic.apply(start), null));

        while (!frontier.isEmpty()) {
            ANode current = frontier.poll();

            Double prevG = explored.get(current.loc());
            if (prevG != null && prevG <= current.g()) continue;

            explored.put(current.loc(), current.g());
            exploredCount++;

            if (isGoal(current.loc())) {
                // reconstruct path
                LinkedList<MazeLocation> path = new LinkedList<>();
                for (ANode n = current; n != null; n = n.parent()) {
                    path.addFirst(n.loc());
                }
                return new SearchResult(path, exploredCount);
            }

            for (MazeLocation s : successors(current.loc())) {
                double g = current.g() + 1;
                Double known = explored.get(s);
                if (known == null || g < known) {
                    frontier.offer(new ANode(s, g, g + heuristic.apply(s), current));
                }
            }
        }
        return SearchResult.empty(exploredCount);
    }
}
