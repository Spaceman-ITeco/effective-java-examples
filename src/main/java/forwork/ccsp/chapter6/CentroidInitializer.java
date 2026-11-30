package forwork.ccsp.chapter6;

import java.util.List;
import java.util.random.RandomGenerator;

/**
 * Стратегия выбора стартовых центроидов.
 * Возвращает ровно k центроидов, каждый — DataPoint той же размерности,
 * что и точки выборки.
 */
@FunctionalInterface
public interface CentroidInitializer {
    List<DataPoint> initialize(List<DataPoint> points, int k, RandomGenerator rng);
}
