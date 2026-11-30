package code.mu.java.tasker;

import java.util.Arrays;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

//¬ыведите в консоль все целые числа от 1 до 100.
public class Task11 {
  public static void main(String[] args) {

    int i;
    for (i = 0; i <100; i++)
        System.out.print(i + 1 +" ");
    System.out.println();
      IntStream.range(0, 100)
              .forEach(j -> System.out.print(j + 1 + " "));
      System.out.println();
      String result = IntStream.rangeClosed(1, 100)
              .mapToObj(String::valueOf)
              .collect(Collectors.joining(" "));

      System.out.print(result);
      System.out.println();
      Stream.iterate(1, k -> k + 1)
              .limit(100)
              .forEach(k -> System.out.print(k + " "));
      System.out.println();
      int[] arr = new int[100];
      for (int m = 0; m < 100; m++) arr[m] = m + 1;

      Arrays.stream(arr).forEach(m -> System.out.print(m + " "));
     }
}
