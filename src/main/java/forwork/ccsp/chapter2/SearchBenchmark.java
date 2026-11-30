package forwork.ccsp.chapter2;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public class SearchBenchmark {

    // ---------- Функции из главы ----------

    public static <T extends Comparable<T>> boolean linearContains(List<T> list, T key) {
        for (T item : list) {
            if (item.compareTo(key) == 0) {
                return true;
            }
        }
        return false;
    }

    public static <T extends Comparable<T>> boolean binaryContains(List<T> sortedList, T key) {
        int low = 0;
        int high = sortedList.size() - 1;
        while (low <= high) {
            int middle = (low + high) / 2;
            int comparison = sortedList.get(middle).compareTo(key);
            if (comparison < 0) {
                low = middle + 1;
            } else if (comparison > 0) {
                high = middle - 1;
            } else {
                return true;
            }
        }
        return false;
    }

    // ---------- Бенчмарк ----------

    public static void main(String[] args) {
        final int N = 1_000_000;
        Random rnd = new Random(42);

        // Создаём список из миллиона случайных чисел
        List<Integer> numbers = new ArrayList<>(N);
        for (int i = 0; i < N; i++) {
            numbers.add(rnd.nextInt(10 * N)); // 0..9_999_999
        }

        // Для бинарного поиска список обязан быть отсортирован
        List<Integer> sorted = new ArrayList<>(numbers);
        Collections.sort(sorted);

        // Тестовые ключи: существующие, отсутствующие и граничные
        int[] keys = {
                0,                                    // возможно есть
                numbers.get(0),                       // точно есть
                numbers.get(N / 2),                   // точно есть
                numbers.get(N - 1),                   // точно есть
                10 * N + 1,                           // точно нет (больше макс.)
                rnd.nextInt(10 * N),                  // случайный
        };

        System.out.printf("%-14s %-10s %-18s %-18s %-10s%n",
                "Ключ", "Найден", "linearContains, мс", "binaryContains, мс", "Ускорение");

        for (int key : keys) {
            // Прогрев JIT
            linearContains(numbers, key);
            binaryContains(sorted, key);

            long tLin = time(() -> linearContains(numbers, key));
            long tBin = time(() -> binaryContains(sorted, key));

            boolean found = linearContains(numbers, key);
            double speedup = tBin == 0 ? Double.POSITIVE_INFINITY
                    : (double) tLin / tBin;

            System.out.printf("%-14d %-10s %-18d %-18d %-10s%n",
                    key, found ? "да" : "нет",
                    tLin, tBin,
                    tBin == 0 ? "—" : String.format("%.1fx", speedup));
        }
    }

    private static long time(Runnable task) {
        // Несколько прогонов, берём лучший результат — снижаем шум JIT/GC
        long best = Long.MAX_VALUE;
        for (int i = 0; i < 5; i++) {
            long start = System.nanoTime();
            task.run();
            long elapsed = System.nanoTime() - start;
            if (elapsed < best) best = elapsed;
        }
        return best / 1_000_000; // в миллисекундах
    }
}
