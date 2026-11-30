package forwork.ccsp.chapter6;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.*;
import java.util.Random;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

public class KMeansScatterPanelTest {
    @Test
    void separatesWellSeparatedClouds() {
        var points = new ArrayList<DataPoint>();
        for (int i = 0; i < 30; i++) points.add(new DataPoint(List.of(0.0 + i * 0.01, 0.0)));
        for (int i = 0; i < 30; i++) points.add(new DataPoint(List.of(10.0 + i * 0.01, 10.0)));

        KMeans km = new KMeans(points, 2, new Random(42));

        // ѕервые 30 точек Ч в одном кластере, вторые 30 Ч в другом
        Set<Integer> leftClusters  = new HashSet<>();
        Set<Integer> rightClusters = new HashSet<>();
        for (int i = 0; i < 30; i++) leftClusters.add(km.assignments[i]);
        for (int i = 30; i < 60; i++) rightClusters.add(km.assignments[i]);

        assertEquals(1, leftClusters.size());
        assertEquals(1, rightClusters.size());
        assertNotEquals(leftClusters.iterator().next(), rightClusters.iterator().next());
    }
}
