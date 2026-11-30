package forwork.ccsp.chapter1;

import java.math.BigInteger;

public class FibN {
    public static BigInteger fib(int n) {
        if (n < 0) throw new IllegalArgumentException("n must be >= 0");

        BigInteger a = BigInteger.ZERO; // F(0)
        BigInteger b = BigInteger.ONE;  // F(1)

        for (int i = 0; i < n; i++) {
            BigInteger next = a.add(b);
            a = b;
            b = next;
        }
        return a;
    }
    public static void main(String[] args) {
        System.out.println(fib(10));   // 55
        System.out.println(fib(100));  // 354224848179261915075
        System.out.println(fib(1000)); // очень длинное число
    }
}
