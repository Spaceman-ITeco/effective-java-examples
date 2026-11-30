package forwork.ccsp.chapter1;

public class FibBench {
    public static void main(String[] args) {
        int[] ns = {100, 1_000, 5_000, 20_000};

        for (int n : ns) {
            long t1 = time(() -> FibN.fib(n));
            long t2 = time(() -> FibBenchmarkTest.fibMatrix(n));

            System.out.printf("n=%-6d iterative=%-6d ms   matrix=%-6d ms%n",
                    n, t1, t2);
        }
    }

    static long time(Runnable r) {
        r.run(); // прогрев
        long s = System.nanoTime();
        r.run();
        return (System.nanoTime() - s) / 1_000_000;
    }
}
