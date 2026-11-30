package forwork.ccsp.chapter3;

import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class WordSearchConstraintTest {

    @Test
    void identicalLettersOverlapAllowed() {
        WordSearchConstraint c = new WordSearchConstraint(List.of("CAT", "CAR"));
        Map<String, List<GridLocation>> a = new HashMap<>();
        a.put("CAT", List.of(new GridLocation(0,0), new GridLocation(0,1), new GridLocation(0,2)));
        a.put("CAR", List.of(new GridLocation(0,0), new GridLocation(1,0), new GridLocation(2,0)));
        assertTrue(c.isValid(a)); // общая 'C' в (0,0)
    }

    @Test
    void differentLettersConflict() {
        WordSearchConstraint c = new WordSearchConstraint(List.of("CAT", "DOG"));
        Map<String, List<GridLocation>> a = new HashMap<>();
        a.put("CAT", List.of(new GridLocation(0,0), new GridLocation(0,1), new GridLocation(0,2)));
        a.put("DOG", List.of(new GridLocation(0,0), new GridLocation(1,0), new GridLocation(2,0)));
        assertFalse(c.isValid(a)); // 'C' vs 'D' в (0,0)
    }

    @Test
    void nonOverlappingAlwaysValid() {
        WordSearchConstraint c = new WordSearchConstraint(List.of("CAT", "DOG"));
        Map<String, List<GridLocation>> a = new HashMap<>();
        a.put("CAT", List.of(new GridLocation(0,0), new GridLocation(0,1), new GridLocation(0,2)));
        a.put("DOG", List.of(new GridLocation(1,0), new GridLocation(1,1), new GridLocation(1,2)));
        assertTrue(c.isValid(a));
    }
}
