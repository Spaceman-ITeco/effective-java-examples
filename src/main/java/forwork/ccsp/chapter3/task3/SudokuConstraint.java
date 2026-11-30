package forwork.ccsp.chapter3.task3;

import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

class SudokuConstraint extends Constraint<SudokuLocation, Integer> {

    public SudokuConstraint(List<SudokuLocation> cells) {
        super(cells);
    }

    @Override
    public boolean isValid(Map<SudokuLocation, Integer> assignment) {
        Set<Integer> seen = new HashSet<>();
        for (SudokuLocation cell : variables) {
            Integer value = assignment.get(cell);
            if (value == null) continue;                 // ещё не назначена
            if (!seen.add(value)) return false;          // дубликат
        }
        return true;
    }
}
