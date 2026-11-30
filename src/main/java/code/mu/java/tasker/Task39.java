package code.mu.java.tasker;

import java.util.stream.DoubleStream;
import java.util.stream.Stream;

// Дано некоторое число:
// float num = 12345;
//
// Делите его на два столько раз, пока результат не будет меньше 10. Сколько итераций для этого
// потребуется?
public class Task39 {
    public static void main(String[] args){
        float num =  12345;
        float num1 = num;
        long count = 0;
        while (num>=10)
        { num = num/2;
            count = count+1;}
        System.out.println(count);
      count = DoubleStream.iterate(
                        num1,           // seed
                        n -> n >= 10,      // условие продолжения
                        n -> n / 2)        // шаг
                .count();

        System.out.println(count);
        count = DoubleStream.iterate(num1, n -> n / 2)
                .takeWhile(n -> n >= 10)
                .count();

        System.out.println(count);     // 11
        count = Stream.iterate(num1, n -> n >= 10, n -> n / 2)
                .count();

        System.out.println(count);     // 11
    }
}
