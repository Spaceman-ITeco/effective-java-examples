package forwork.ccsp.chapter3;

import org.junit.jupiter.api.Test;
import java.util.*;
import static org.junit.jupiter.api.Assertions.*;

class GridLocationTest {

    @Test
    void equalsAndHashCodeByCoordinates() {
        GridLocation a = new GridLocation(2, 3);
        GridLocation b = new GridLocation(2, 3);
        GridLocation c = new GridLocation(3, 2);

        assertEquals(a, b);
        assertEquals(a.hashCode(), b.hashCode());
        assertNotEquals(a, c);
    }

    @Test
    void usableAsHashMapKey() {
        Map<GridLocation, Character> map = new HashMap<>();
        map.put(new GridLocation(0, 0), 'C');
        // Тот же адрес — находим букву
        assertEquals('C', map.get(new GridLocation(0, 0)));
    }

    @Test
    void directionStepsCorrectly() {
        GridLocation start = new GridLocation(2, 2);
        GridLocation.Direction d = GridLocation.Direction.DOWN_RIGHT;

        GridLocation next = new GridLocation(
                start.row + d.deltaRow,
                start.column + d.deltaColumn);

        assertEquals(new GridLocation(3, 3), next);
    }
}