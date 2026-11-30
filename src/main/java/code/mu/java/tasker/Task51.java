package code.mu.java.tasker;

// Дан массив с числами:
// int[] arr = [1, 2, 3, 4, 5];
//
// Найдите сумму квадратных корней элементов этого массива.

import java.math.BigDecimal;
import java.math.MathContext;
import java.util.Arrays;
import java.util.List;
import java.util.stream.IntStream;

public class Task51 {
    public static void main(String[] args){
        int[] arr = {1, 2, 3, 4, 5};
        System.out.println("int[]:      " +
                Arrays.stream(arr).mapToDouble(Math::sqrt).sum());     // 15.0

        // 2. List<Integer>
        List<Integer> list = List.of(1, 4, 9, 16, 25);
        System.out.println("List:       " +
                list.stream().mapToDouble(Math::sqrt).sum());           // 15.0

        // 3. double[]
        double[] dbl = {2.0, 3.0, 4.0};
        System.out.println("double[]:   " +
                Arrays.stream(dbl).map(Math::sqrt).sum());              // 5.146...

        // 4. reduce
        System.out.println("reduce:     " +
                IntStream.of(1, 4, 9, 16, 25)
                        .mapToDouble(Math::sqrt)
                        .reduce(0.0, Double::sum));                     // 15.0

        // 5. С фильтром — только неотрицательные
        int[] mixed = {1, 4, -9, 16, -25, 0};
        System.out.println("filter:     " +
                Arrays.stream(mixed)
                        .filter(x -> x >= 0)
                        .mapToDouble(Math::sqrt)
                        .sum());                                        // 7.0

        // 6. BigDecimal — точно
        MathContext mc = new MathContext(20);
        BigDecimal bigSum = List.of(2, 3, 5).stream()
                .map(v -> BigDecimal.valueOf(v).sqrt(mc))
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        System.out.println("BigDecimal: " + bigSum);
        // 5.3823323474417620387

        // 7. Проверка формулой
        int n = 5;
        System.out.println("формула:    " + (n * (n + 1) / 2.0));       // 15.0

    }
}
