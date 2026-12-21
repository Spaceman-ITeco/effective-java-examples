package code.mu.java.tasker;

import java.util.Arrays;

// Дан массив с целыми числами:
// int[] arr = {1, 2, 3, 0, 4, 5};
//
// Выведите в консоль элементы этого массива до первого нуля.
public class Task59 {
  public static void main(String[] args) {
    int[] arr = {1, 2, 11, 0, 4, 5, 0, 0, 6, 7};
    for (int x : arr) {
      if (x == 0) break; // стоп на первом отрицательном
      System.out.print(x + " ");
    }
    System.out.println();
      Arrays.stream(arr)
              .takeWhile(x -> x > 0)        // берём, пока условие истинно
              .forEach(x -> System.out.print(x + " "));
    System.out.println();
      Arrays.stream(arr).takeWhile(x -> x != 0).forEach(x -> System.out.print(x + " "));
  }
}
