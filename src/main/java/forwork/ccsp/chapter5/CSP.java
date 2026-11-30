package forwork.ccsp.chapter5;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class CSP<V, D> {

  private final List<V> variables;
  private final Map<V, List<D>> domains = new HashMap<>();
  private final List<Constraint<V, D>> constraints = new ArrayList<>();

  public CSP(List<V> variables) {
    this.variables = List.copyOf(variables);
  }

  public void addDomain(V variable, List<D> domain) {
    domains.put(variable, List.copyOf(domain));
  }

  public void addConstraint(Constraint<V, D> constraint) {
    constraints.add(constraint);
  }

  public List<V> variables() {
    return variables;
  }

  public List<D> domain(V v) {
    return domains.get(v);
  }

  public List<Constraint<V, D>> constraints() {
    return constraints;
  }
}
