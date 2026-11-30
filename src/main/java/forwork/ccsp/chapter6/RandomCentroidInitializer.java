package forwork.ccsp.chapter6;
import java.util.ArrayList;
import java.util.List;
import java.util.random.RandomGenerator;

public class RandomCentroidInitializer implements CentroidInitializer {

    @Override
    public List<DataPoint> initialize(List<DataPoint> points, int k, RandomGenerator rng) {
        if (k < 1 || k > points.size()) {
            throw new IllegalArgumentException("k вне допустимого диапазона");
        }
        List<DataPoint> shuffled = new ArrayList<>(points);
        for (int i = shuffled.size() - 1; i > 0; i--) {
            int j = rng.nextInt(i + 1);
            var tmp = shuffled.get(i);
            shuffled.set(i, shuffled.get(j));
            shuffled.set(j, tmp);
        }
        List<DataPoint> result = new ArrayList<>(k);
        for (int i = 0; i < k; i++) {
            result.add(new DataPoint(shuffled.get(i).dimensions));
        }
        return result;
    }
}
