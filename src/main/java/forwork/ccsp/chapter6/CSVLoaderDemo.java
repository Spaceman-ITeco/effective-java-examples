package forwork.ccsp.chapter6;

import java.io.IOException;
import java.nio.file.Path;
import java.util.List;

public class CSVLoaderDemo {
    public static void main(String[] args) throws IOException {
        List<DataPoint> points = CSVLoader.load(Path.of("src/main/java/forwork/ccsp/chapter6/iris.csv"));

        System.out.println("Загружено точек: " + points.size());
        System.out.println("Первая: " + points.get(0));
        System.out.println("Размерность: " + points.get(0).numDimensions);

        // Проверим расстояние между двумя точками
        double d = points.get(0).distance(points.get(1));
        System.out.printf("Расстояние 0↔1: %.4f%n", d);
    }
}
