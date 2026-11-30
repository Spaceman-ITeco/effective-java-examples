package forwork.ccsp.chapter2;

import java.util.*;
import java.util.function.Function;

/** Координата в лабиринте. */
record MazeLocation(int row, int column) {}

/** Результат поиска: путь плюс число просмотренных состояний. */
record SearchResult(List<MazeLocation> path, int statesExplored) {
    static SearchResult empty(int explored) {
        return new SearchResult(Collections.emptyList(), explored);
    }
}

/** Узел для DFS/BFS. */
final class Node<T> {
    final T state;
    final Node<T> parent;

    Node(T state, Node<T> parent) {
        this.state = state;
        this.parent = parent;
    }
}
