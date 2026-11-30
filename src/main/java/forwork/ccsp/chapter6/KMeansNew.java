package forwork.ccsp.chapter6;

import java.util.ArrayList;
import java.util.List;
import java.util.random.RandomGenerator;

public class KMeansNew {

    public final int numClusters;
    public final List<DataPoint> centroids;
    public final List<DataPoint> points;
    public final int[] assignments;
    public int iterations;

    /** Конструктор с внешней стратегией инициализации. */
    public KMeansNew(List<DataPoint> points,
                  int numClusters,
                  CentroidInitializer initializer,
                  RandomGenerator rng) {

        if (numClusters < 1) throw new IllegalArgumentException("k >= 1");
        if (numClusters > points.size()) throw new IllegalArgumentException("k > точек");
        if (points.isEmpty()) throw new IllegalArgumentException("Пустая выборка");

        int dims = points.get(0).numDimensions;
        for (DataPoint p : points) {
            if (p.numDimensions != dims) {
                throw new IllegalArgumentException("Несогласованная размерность точек");
            }
        }

        this.numClusters = numClusters;
        this.points = points;
        this.assignments = new int[points.size()];

        this.centroids = initializer.initialize(points, numClusters, rng);
        if (centroids.size() != numClusters) {
            throw new IllegalStateException(
                    "Инициализатор вернул " + centroids.size()
                            + " центроидов вместо " + numClusters);
        }

        run();
    }

    /** Удобный конструктор со стратегией по умолчанию (случайные точки). */
    public KMeansNew(List<DataPoint> points, int numClusters, RandomGenerator rng) {
        this(points, numClusters, new RandomCentroidInitializer(), rng);
    }

    /** Удобный конструктор с явно заданными центроидами. */
    public static KMeansNew withFixedCentroids(List<DataPoint> points,
                                            List<DataPoint> initialCentroids,
                                            RandomGenerator rng) {
        return new KMeansNew(points,
                initialCentroids.size(),
                new FixedCentroidInitializer(initialCentroids),
                rng);
    }

    /** Ещё один удобный конструктор: массив координат. */
    public static KMeansNew withFixedCentroids(List<DataPoint> points,
                                            double[][] coords,
                                            RandomGenerator rng) {
        return new KMeansNew(points,
                coords.length,
                FixedCentroidInitializer.of(coords),
                rng);
    }

    // ---------- Основной цикл ----------

    private void run() {
        boolean changed = true;
        int maxIterations = 100;

        while (changed && iterations < maxIterations) {
            changed = assignClusters();
            recomputeCentroids();
            iterations++;
        }
    }

    private boolean assignClusters() {
        boolean changed = false;
        for (int i = 0; i < points.size(); i++) {
            int best = nearestCentroid(points.get(i));
            if (assignments[i] != best) {
                assignments[i] = best;
                changed = true;
            }
        }
        return changed;
    }

    private int nearestCentroid(DataPoint p) {
        int best = 0;
        double bestDist = Double.MAX_VALUE;
        for (int c = 0; c < centroids.size(); c++) {
            double d = p.distance(centroids.get(c));
            if (d < bestDist) { bestDist = d; best = c; }
        }
        return best;
    }

    private void recomputeCentroids() {
        int dims = centroids.get(0).numDimensions;
        double[][] sums = new double[numClusters][dims];
        int[] counts = new int[numClusters];

        for (int i = 0; i < points.size(); i++) {
            int c = assignments[i];
            counts[c]++;
            for (int d = 0; d < dims; d++) {
                sums[c][d] += points.get(i).dimensions.get(d);
            }
        }
        for (int c = 0; c < numClusters; c++) {
            if (counts[c] == 0) continue;    // пустой кластер — центроид остаётся
            List<Double> mean = new ArrayList<>(dims);
            for (int d = 0; d < dims; d++) mean.add(sums[c][d] / counts[c]);
            centroids.set(c, new DataPoint(mean));
        }
    }
}
