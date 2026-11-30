package forwork.ccsp.chapter3;

import java.util.Objects;

import java.util.Objects;

public class GridLocation {

    public final int row;
    public final int column;

    public GridLocation(int row, int column) {
        this.row = row;
        this.column = column;
    }

    /** Направления, в которых может «расти» слово. */
    public enum Direction {
        RIGHT     ( 0,  1),
        LEFT      ( 0, -1),
        DOWN      ( 1,  0),
        UP        (-1,  0),
        DOWN_RIGHT( 1,  1),
        DOWN_LEFT ( 1, -1),
        UP_RIGHT  (-1,  1),
        UP_LEFT   (-1, -1);

        public final int deltaRow;
        public final int deltaColumn;

        Direction(int deltaRow, int deltaColumn) {
            this.deltaRow = deltaRow;
            this.deltaColumn = deltaColumn;
        }
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof GridLocation)) return false;
        GridLocation other = (GridLocation) o;
        return row == other.row && column == other.column;
    }

    @Override
    public int hashCode() {
        return Objects.hash(row, column);
    }

    @Override
    public String toString() {
        return "(" + row + ", " + column + ")";
    }
}
