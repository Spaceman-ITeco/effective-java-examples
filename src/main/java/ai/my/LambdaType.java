package ai.my;

import java.util.function.IntUnaryOperator;

public class LambdaType {
    public static void main(String[] args) {
        // ✅ Правильно — явный функциональный интерфейс
        IntUnaryOperator fn = (int x) -> x * 2;
        System.out.println(fn.applyAsInt(5));   // 10

        // ✅ С бок­сингом
        java.util.function.Function<Integer, Integer> fn2 = (Integer x) -> x * 2;
        System.out.println(fn2.apply(5));       // 10

        // ✅ Свой интерфейс
        IntOp fn3 = (int x) -> x * 2;
        System.out.println(fn3.apply(5));       // 10

        // ❌ Не скомпилируется
        // var fn4 = (int x) -> x * 2;
        // cannot infer type: lambda expression requires an explicit target type
    }

    @FunctionalInterface
    interface IntOp {
        int apply(int x);
    }
}
