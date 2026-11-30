package forwork.ccsp.chapter1;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.api.DisplayName;

import java.math.BigInteger;

import static org.junit.jupiter.api.Assertions.*;

class FibNTest {

    @Test
    @DisplayName("Базовые значения: F(0)=0, F(1)=1, F(2)=1")
    void baseCases() {
        assertEquals(BigInteger.ZERO, FibN.fib(0));
        assertEquals(BigInteger.ONE,  FibN.fib(1));
        assertEquals(BigInteger.ONE,  FibN.fib(2));
    }

    @ParameterizedTest(name = "F({0}) = {1}")
    @CsvSource({
            "3,  2",
            "4,  3",
            "5,  5",
            "6,  8",
            "7,  13",
            "8,  21",
            "9,  34",
            "10, 55"
    })
    void knownValues(int n, String expected) {
        assertEquals(new BigInteger(expected), FibN.fib(n));
    }

    @Test
    @DisplayName("F(100) = 354224848179261915075")
    void fib100() {
        assertEquals(
                new BigInteger("354224848179261915075"),
                FibN.fib(100)
        );
    }

    @Test
    @DisplayName("Отрицательное n бросает IllegalArgumentException")
    void negativeThrows() {
        assertThrows(IllegalArgumentException.class, () -> FibN.fib(-1));
        assertThrows(IllegalArgumentException.class, () -> FibN.fib(-100));
    }

    @Test
    @DisplayName("Рекуррентное свойство: F(n) = F(n-1) + F(n-2)")
    void recurrenceHolds() {
        for (int n = 2; n <= 500; n++) {
            BigInteger fn  = FibN.fib(n);
            BigInteger fn1 = FibN.fib(n - 1);
            BigInteger fn2 = FibN.fib(n - 2);
            assertEquals(fn1.add(fn2), fn,
                    "Нарушено свойство Фибоначчи при n=" + n);
        }
    }

    @Test
    @DisplayName("Каждое число больше предыдущего (n >= 2)")
    void strictlyIncreasing() {
        BigInteger prev = FibN.fib(1);
        for (int n = 2; n <= 300; n++) {
            BigInteger cur = FibN.fib(n);
            assertTrue(cur.compareTo(prev) > 0, "F(" + n + ") <= F(" + (n-1) + ")");
            prev = cur;
        }
    }

    @Test
    @DisplayName("Совпадение с эталоном, посчитанным через BigInteger вручную")
    void matchesReference() {
        BigInteger a = BigInteger.ZERO, b = BigInteger.ONE;
        for (int n = 0; n <= 1000; n++) {
            assertEquals(a, FibN.fib(n), "Расхождение при n=" + n);
            BigInteger next = a.add(b);
            a = b;
            b = next;
        }
    }

    @Test
    @DisplayName("Очень большое n не падает (проверка длины результата)")
    void hugeN() {
        int n = 10_000;
        BigInteger fn = FibN.fib(n);
        // Количество десятичных цифр F(n) ? n * log10(?) ? n * 0.2089876
        int expectedDigits = (int) Math.floor(n * 0.2089876) + 1;
        assertTrue(fn.toString().length() >= expectedDigits - 1);
    }
}
