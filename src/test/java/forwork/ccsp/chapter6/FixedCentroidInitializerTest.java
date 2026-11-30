package forwork.ccsp.chapter6;

import org.junit.jupiter.api.Test;
import java.util.List;
import java.util.Random;
import static org.junit.jupiter.api.Assertions.*;

class FixedCentroidInitializerTest {

    @Test
    void usesProvidedCentroidsExactly() {
        List<DataPoint> points = List.of(
                new DataPoint(List.of(0.0, 0.0)),
                new DataPoint(List.of(10.0, 10.0))
        );

        // явно говорим алгоритму: центроиды уже сто€т там, где надо
        KMeansNew km = KMeansNew.withFixedCentroids(
                points,
                new double[][]{{0.0, 0.0}, {10.0, 10.0}},
                new Random(1)
        );

        // ѕосле нескольких итераций центроиды совпадут с кластерами
        assertEquals(0, km.assignments[0]);
        assertEquals(1, km.assignments[1]);
    }

    @Test
    void wrongNumberOfCentroidsThrows() {
        List<DataPoint> points = List.of(
                new DataPoint(List.of(0.0)),
                new DataPoint(List.of(1.0))
        );
        assertThrows(IllegalArgumentException.class, () ->
                KMeansNew.withFixedCentroids(
                        points,
                        new double[][]{{0.0}},   // 1 центроид вместо 2
                        new Random(1)));
    }

    @Test
    void wrongDimensionThrows() {
        List<DataPoint> points = List.of(
                new DataPoint(List.of(0.0, 0.0)),
                new DataPoint(List.of(1.0, 1.0))
        );
        assertThrows(IllegalArgumentException.class, () ->
                KMeansNew.withFixedCentroids(
                        points,
                        new double[][]{{0.0, 0.0}, {1.0}},   // 1D центр
                        new Random(1)));
    }

    @Test
    void externalMutationDoesNotAffectKMeans() {
        List<DataPoint> seeds = List.of(
                new DataPoint(List.of(0.0, 0.0)),
                new DataPoint(List.of(5.0, 5.0))
        );
        FixedCentroidInitializer init = new FixedCentroidInitializer(seeds);

        List<DataPoint> list1 = init.initialize(
                List.of(new DataPoint(List.of(0.0, 0.0))), 2, new Random(1));
        List<DataPoint> list2 = init.initialize(
                List.of(new DataPoint(List.of(0.0, 0.0))), 2, new Random(1));

        // ¬нешние модификации исходного списка не вли€ют на будущие вызовы
        assertNotSame(list1.get(0), list2.get(0));
        assertEquals(list1.get(0).dimensions, list2.get(0).dimensions);
    }

    @Test
    void kMeansPlusPlusProducesCorrectNumberOfCentroids() {
        List<DataPoint> points = List.of(
                new DataPoint(List.of(0.0, 0.0)),
                new DataPoint(List.of(1.0, 1.0)),
                new DataPoint(List.of(5.0, 5.0)),
                new DataPoint(List.of(6.0, 6.0))
        );
        KMeansNew km = new KMeansNew(points, 2, new KMeansPlusPlusInitializer(), new Random(42));
        assertEquals(2, km.centroids.size());
        assertEquals(2, km.numClusters);
    }
}
