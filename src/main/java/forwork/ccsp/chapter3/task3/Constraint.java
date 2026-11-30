package forwork.ccsp.chapter3.task3;

import java.util.*;

abstract class Constraint<V, D> {
    public final List<V> variables;
    public Constraint(List<V> variables) { this.variables = variables; }
    public abstract boolean isValid(Map<V, D> assignment);
}

class CSP<V, D> {
    private final List<V> variables;
    private final Map<V, List<D>> domains = new HashMap<>();
    private final Map<V, List<Constraint<V, D>>> constraints = new HashMap<>();

    public CSP(List<V> variables) {
        this.variables = variables;
        for (V v : variables) constraints.put(v, new ArrayList<>());
    }

    public void addDomain(V variable, List<D> domain) {
        domains.put(variable, domain);
    }

    public void addConstraint(Constraint<V, D> constraint) {
        for (V v : constraint.variables) {
            if (!variables.contains(v)) {
                throw new IllegalArgumentException("Переменная вне CSP: " + v);
            }
            constraints.get(v).add(constraint);
        }
    }

    private boolean consistent(V variable, Map<V, D> assignment) {
        for (Constraint<V, D> c : constraints.get(variable)) {
            if (!c.isValid(assignment)) return false;
        }
        return true;
    }

    public Optional<Map<V, D>> solve() {
        Map<V, D> assignment = new HashMap<>();
        return Optional.ofNullable(backtrack(assignment));
    }

    private Map<V, D> backtrack(Map<V, D> assignment) {
        if (assignment.size() == variables.size()) {
            return new HashMap<>(assignment);
        }

        // MRV: клетка с наименьшим оставшимся доменом
        V best = null;
        List<D> bestDomain = null;
        for (V v : variables) {
            if (assignment.containsKey(v)) continue;
            List<D> d = domains.get(v);
            if (bestDomain == null || d.size() < bestDomain.size()) {
                best = v;
                bestDomain = d;
                if (d.size() == 1) break;
            }
        }

        for (D value : bestDomain) {
            assignment.put(best, value);
            if (consistent(best, assignment)) {
                Map<V, D> result = backtrack(assignment);
                if (result != null) return result;
            }
            assignment.remove(best);
        }
        return null;
    }
}
