package forwork.ccsp.chapter5;

import java.util.*;

/** ќграничение над переменными типа V со значени€ми типа D. */
public abstract class Constraint<V, D> {
    public final List<V> variables;

    public Constraint(List<V> variables) {
        this.variables = variables;
    }

    /** —колько переменных ограничени€ уже назначены. */
    public int assignedCount(Map<V, D> assignment) {
        int n = 0;
        for (V v : variables) if (assignment.containsKey(v)) n++;
        return n;
    }

    public abstract boolean isValid(Map<V, D> assignment);
}

