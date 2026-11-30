// CSP.java
// From Classic Computer Science Problems in Java Chapter 3
// Copyright 2020 David Kopec
//
// Licensed under the Apache License, Version 2.0 (the "License");
// you may not use this file except in compliance with the License.
// You may obtain a copy of the License at
//
// http://www.apache.org/licenses/LICENSE-2.0
//
// Unless required by applicable law or agreed to in writing, software
// distributed under the License is distributed on an "AS IS" BASIS,
// WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
// See the License for the specific language governing permissions and
// limitations under the License.

package forwork.ccsp.chapter3;

import java.util.*;

public class CSP<V, D> {

	private final List<V> variables;
	private final Map<V, List<D>> domains = new HashMap<>();
	private final Map<V, List<Constraint<V, D>>> constraints = new HashMap<>();

	public CSP(List<V> variables) {
		this.variables = variables;
		for (V v : variables) {
			constraints.put(v, new ArrayList<>());
		}
	}

	public void addVariableDomains(Map<V, List<D>> variableDomains) {
		domains.putAll(variableDomains);
	}

	public void addConstraint(Constraint<V, D> constraint) {
		for (V v : constraint.variables) {
			if (!variables.contains(v)) {
				throw new IllegalArgumentException("Переменная не из CSP: " + v);
			}
			constraints.get(v).add(constraint);
		}
	}

	/** Проверка всех ограничений, затрагивающих variable. */
	private boolean consistent(V variable, Map<V, D> assignment) {
		for (Constraint<V, D> c : constraints.get(variable)) {
			if (!c.isValid((Map<String, List<GridLocation>>) assignment)) return false;
		}
		return true;
	}

	/** Backtracking с эвристикой MRV. */
	public Optional<Map<V, D>> backtrackingSearch() {
		Map<V, D> assignment = new HashMap<>();
		return Optional.ofNullable(backtrack(assignment));
	}

	private Map<V, D> backtrack(Map<V, D> assignment) {
		if (assignment.size() == variables.size()) {
			return new HashMap<>(assignment);
		}

		// MRV: переменная с наименьшим доменом среди ещё не назначенных
		V unassigned = null;
		for (V v : variables) {
			if (assignment.containsKey(v)) continue;
			if (unassigned == null
					|| domains.get(v).size() < domains.get(unassigned).size()) {
				unassigned = v;
			}
		}

		for (D value : domains.get(unassigned)) {
			assignment.put(unassigned, value);
			if (consistent(unassigned, assignment)) {
				Map<V, D> result = backtrack(assignment);
				if (result != null) return result;
			}
			assignment.remove(unassigned);
		}
		return null;
	}
}