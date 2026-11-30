package forwork.ccsp.chapter6;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class CSVLoaderTest {

    @Test
    void loadsPointsWithHeader(@TempDir Path tmp) throws IOException {
        Path file = tmp.resolve("data.csv");
        Files.writeString(file, """
                a,b,c
                1.0,2.0,3.0
                4.0,5.0,6.0
                """);

        List<DataPoint> points = CSVLoader.load(file, true, ",");

        assertEquals(2, points.size());
        assertEquals(3, points.get(0).numDimensions);
        assertEquals("[1.0, 2.0, 3.0]", points.get(0).toString());
    }

    @Test
    void skipsEmptyLinesAndBlankCells(@TempDir Path tmp) throws IOException {
        Path file = tmp.resolve("data.csv");
        Files.writeString(file, """
                1.0,2.0
                
                3.0, , 4.0
                """);

        List<DataPoint> points = CSVLoader.load(file, false, ",");

        assertEquals(2, points.size());
        assertEquals(2, points.get(0).numDimensions);
        assertEquals(2, points.get(1).numDimensions); // пуста€ €чейка пропущена
    }

    @Test
    void throwsOnNonNumericData(@TempDir Path tmp) throws IOException {
        Path file = tmp.resolve("bad.csv");
        Files.writeString(file, "1.0,abc,3.0\n");

        assertThrows(NumberFormatException.class,
                () -> CSVLoader.load(file, false, ","));
    }

    @Test
    void distancesAreComputedCorrectly(@TempDir Path tmp) throws IOException {
        Path file = tmp.resolve("data.csv");
        Files.writeString(file, """
                0,0
                3,4
                """);

        var points = CSVLoader.load(file, false, ",");
        assertEquals(5.0, points.get(0).distance(points.get(1)), 1e-9);
    }
}
