package forwork.ccsp.chapter6;


import java.util.ArrayList;
import java.util.List;
import java.util.random.RandomGenerator;

public class KMeans {

    public final int numClusters;
    public final List<DataPoint> centroids = new ArrayList<>();
    public final List<DataPoint> points;
    public final int[] assignments;   // для каждой точки — индекс кластера

    public KMeans(List<DataPoint> points, int numClusters, RandomGenerator rng) {
        if (numClusters < 1) throw new IllegalArgumentException("k >= 1");
        if (numClusters > points.size()) throw new IllegalArgumentException("k > точек");
        this.numClusters = numClusters;
        this.points = points;
        this.assignments = new int[points.size()];

        // 1. Инициализация: k случайных точек как центроиды
        List<DataPoint> shuffled = new ArrayList<>(points);
        for (int i = shuffled.size() - 1; i > 0; i--) {
            int j = rng.nextInt(i + 1);
            var tmp = shuffled.get(i);
            shuffled.set(i, shuffled.get(j));
            shuffled.set(j, tmp);
        }
        for (int i = 0; i < numClusters; i++) {
            centroids.add(new DataPoint(shuffled.get(i).dimensions));
        }

        // 2. Основной цикл
        boolean changed = true;
        int iterations = 0;
        int maxIterations = 100;
        while (changed && iterations++ < maxIterations) {
            changed = assignClusters();
            recomputeCentroids();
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
            if (d < bestDist) {
                bestDist = d;
                best = c;
            }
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
            if (counts[c] == 0) continue;
            List<Double> mean = new ArrayList<>(dims);
            for (int d = 0; d < dims; d++) mean.add(sums[c][d] / counts[c]);
            centroids.set(c, new DataPoint(mean));
        }
    }
}
