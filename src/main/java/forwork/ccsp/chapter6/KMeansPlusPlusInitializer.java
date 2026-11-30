package forwork.ccsp.chapter6;

import java.util.ArrayList;
import java.util.List;
import java.util.random.RandomGenerator;

public class KMeansPlusPlusInitializer implements CentroidInitializer {

    @Override
    public List<DataPoint> initialize(List<DataPoint> points, int k, RandomGenerator rng) {
        if (k < 1 || k > points.size()) {
            throw new IllegalArgumentException("k вне допустимого диапазона");
        }

        List<DataPoint> centroids = new ArrayList<>(k);

        // ѕервый Ч случайна€ точка
        DataPoint first = points.get(rng.nextInt(points.size()));
        centroids.add(new DataPoint(first.dimensions));

        double[] distSq = new double[points.size()];
        for (int i = 0; i < points.size(); i++) {
            distSq[i] = sqDist(points.get(i), centroids.get(0));
        }

        //  аждый следующий Ч с веро€тностью, пропорциональной D?(x)
        while (centroids.size() < k) {
            double total = 0;
            for (double d : distSq) total += d;

            double target = rng.nextDouble() * total;
            double running = 0;
            int chosen = points.size() - 1;
            for (int i = 0; i < points.size(); i++) {
                running += distSq[i];
                if (running >= target) { chosen = i; break; }
            }
            DataPoint next = points.get(chosen);
            centroids.add(new DataPoint(next.dimensions));

            for (int i = 0; i < points.size(); i++) {
                double d = sqDist(points.get(i), next);
                if (d < distSq[i]) distSq[i] = d;
            }
        }
        return centroids;
    }

    private static double sqDist(DataPoint a, DataPoint b) {
        double s = 0;
        for (int i = 0; i < a.numDimensions; i++) {
            double diff = a.dimensions.get(i) - b.dimensions.get(i);
            s += diff * diff;
        }
        return s;
    }
}
