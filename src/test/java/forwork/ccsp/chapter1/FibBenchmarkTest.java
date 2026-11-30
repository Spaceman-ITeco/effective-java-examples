package forwork.ccsp.chapter1;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import java.math.BigInteger;
import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;

class FibBenchmarkTest {

    // ---------- Реализации для сравнения ----------

    /** Итеративный O(n). */
    static BigInteger fibIterative(int n) {
        BigInteger a = BigInteger.ZERO, b = BigInteger.ONE;
        for (int i = 0; i < n; i++) {
            BigInteger t = a.add(b);
            a = b;
            b = t;
        }
        return a;
    }

    /** Рекурсивный с мемоизацией. */
    private static final Map<Integer, BigInteger> CACHE = new HashMap<>();
    static BigInteger fibMemo(int n) {
        if (n <= 1) return BigInteger.valueOf(n);
        BigInteger cached = CACHE.get(n);
        if (cached != null) return cached;
        BigInteger res = fibMemo(n - 1).add(fibMemo(n - 2));
        CACHE.put(n, res);
        return res;
    }

    /** Матричный метод O(log n) умножений. */
    static BigInteger fibMatrix(int n) {
        if (n == 0) return BigInteger.ZERO;
        return fibMatrixInternal(n)[0][1];
    }

    private static BigInteger[][] fibMatrixInternal(int n) {
        if (n == 0) {
            return new BigInteger[][]{
                    {BigInteger.ONE,  BigInteger.ZERO},
                    {BigInteger.ZERO, BigInteger.ZERO}
            };
        }
        BigInteger[][] half = fibMatrixInternal(n / 2);
        BigInteger[][] res = mul(half, half);
        if (n % 2 == 1) {
            res = mul(res, new BigInteger[][]{
                    {BigInteger.ONE,  BigInteger.ONE},
                    {BigInteger.ONE,  BigInteger.ZERO}
            });
        }
        return res;
    }

    private static BigInteger[][] mul(BigInteger[][] a, BigInteger[][] b) {
        return new BigInteger[][]{
                {a[0][0].multiply(b[0][0]).add(a[0][1].multiply(b[1][0])),
                        a[0][0].multiply(b[0][1]).add(a[0][1].multiply(b[1][1]))},
                {a[1][0].multiply(b[0][0]).add(a[1][1].multiply(b[1][0])),
                        a[1][0].multiply(b[0][1]).add(a[1][1].multiply(b[1][1]))}
        };
    }

    // ---------- Замер ----------

    private static long time(Runnable r) {
        // прогрев
        r.run();
        long start = System.nanoTime();
        r.run();
        return (System.nanoTime() - start) / 1_000_000; // мс
    }

    @Test
    @DisplayName("Сравнение производительности на n = 5000")
    void compareOnMediumN() {
        final int n = 5_000;

        long tIter = time(() -> fibIterative(n));
        long tMemo = time(() -> { CACHE.clear(); fibMemo(n); });
        long tMat  = time(() -> fibMatrix(n));

        // Проверим, что результаты совпадают
        assertEquals(fibIterative(n), fibMemo(n));
        assertEquals(fibIterative(n), fibMatrix(n));

        System.out.printf("%n=== n = %d ===%n", n);
        System.out.printf("iterative : %d ms%n", tIter);
        System.out.printf("memo      : %d ms%n", tMemo);
        System.out.printf("matrix    : %d ms%n", tMat);
    }

    @Test
    @DisplayName("Сравнение производительности на n = 50 000")
    void compareOnLargeN() {
        final int n = 50_000;

        long tIter = time(() -> fibIterative(n));
        long tMat  = time(() -> fibMatrix(n));

        // Мемоизация рекурсией может упереться в StackOverflow — не используем.
        assertEquals(fibIterative(n), fibMatrix(n));

        System.out.printf("%n=== n = %d ===%n", n);
        System.out.printf("iterative : %d ms%n", tIter);
        System.out.printf("matrix    : %d ms%n", tMat);
    }
}
