package forwork.ccsp.chapter6;

import java.util.ArrayList;
import java.util.List;
import java.util.random.RandomGenerator;

/**
 * Центроиды задаются снаружи — из кода, файла, результата предыдущего запуска и т.п.
 */
public class FixedCentroidInitializer implements CentroidInitializer {

    private final List<DataPoint> initialCentroids;

    public FixedCentroidInitializer(List<DataPoint> initialCentroids) {
        if (initialCentroids == null || initialCentroids.isEmpty()) {
            throw new IllegalArgumentException("Нужен хотя бы один центроид");
        }
        // Глубокая копия, чтобы внешний код не мог изменить состояние алгоритма
        this.initialCentroids = new ArrayList<>(initialCentroids.size());
        for (DataPoint p : initialCentroids) {
            this.initialCentroids.add(new DataPoint(p.dimensions));
        }
    }

    /** Удобный конструктор из «сырых» координат. */
    public static FixedCentroidInitializer of(double[]... coords) {
        List<DataPoint> list = new ArrayList<>(coords.length);
        for (double[] c : coords) {
            List<Double> dims = new ArrayList<>(c.length);
            for (double v : c) dims.add(v);
            list.add(new DataPoint(dims));
        }
        return new FixedCentroidInitializer(list);
    }

    @Override
    public List<DataPoint> initialize(List<DataPoint> points, int k, RandomGenerator rng) {
        if (initialCentroids.size() != k) {
            throw new IllegalArgumentException(
                    "Задано " + initialCentroids.size() + " центроидов, а требуется " + k);
        }
        // Проверим размерность
        int dims = points.get(0).numDimensions;
        for (DataPoint c : initialCentroids) {
            if (c.numDimensions != dims) {
                throw new IllegalArgumentException(
                        "Размерность центроида " + c.numDimensions + " != " + dims);
            }
        }
        // Возвращаем копии, чтобы алгоритм мог свободно их мутировать
        List<DataPoint> copies = new ArrayList<>(initialCentroids.size());
        for (DataPoint c : initialCentroids) copies.add(new DataPoint(c.dimensions));
        return copies;
    }
}