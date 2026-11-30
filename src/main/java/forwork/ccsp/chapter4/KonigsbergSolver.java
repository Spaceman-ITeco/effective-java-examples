package forwork.ccsp.chapter4;

import java.util.List;
import java.util.Map;

public class KonigsbergSolver {

    public static void main(String[] args) {
        // 1. Создаём неориентированный мультиграф
        GraphDirect<String> königsberg = GraphDirect.undirected();

        // 2. Добавляем рёбра (мосты)
        // Мосты между Северным берегом (A) и островами
        königsberg.addEdge("A", "B"); // Мост 1
        königsberg.addEdge("A", "B"); // Мост 2 (ещё один между теми же частями)
        königsberg.addEdge("A", "D"); // Мост 3

        // Мосты между Южным берегом (C) и островами
        königsberg.addEdge("C", "B"); // Мост 4
        königsberg.addEdge("C", "B"); // Мост 5
        königsberg.addEdge("C", "D"); // Мост 6

        // Мост между островами
        königsberg.addEdge("B", "D"); // Мост 7

        System.out.println("Граф Кёнигсберга:");
        System.out.println(königsberg);

        // 3. Проверяем условие Эйлера
        long oddDegreeCount = 0;
        System.out.println("\nСтепени вершин:");
        for (String vertex : königsberg.vertices()) {
            int degree = königsberg.outDegree(vertex); // для неор. графа outDegree == degree
            System.out.printf("  Вершина %s: степень = %d%n", vertex, degree);
            if (degree % 2 != 0) {
                oddDegreeCount++;
            }
        }

        System.out.printf("%nКоличество вершин с нечётной степенью: %d%n", oddDegreeCount);

        // 4. Делаем вывод
        if (oddDegreeCount == 0 || oddDegreeCount == 2) {
            System.out.println("✅ Эйлеров путь СУЩЕСТВУЕТ.");
        } else {
            System.out.println("❌ Эйлеров путь НЕ СУЩЕСТВУЕТ. Обойти все мосты ровно один раз невозможно.");
        }
    }
}
