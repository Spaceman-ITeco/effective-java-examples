package code.mu.java.tasker;

import java.util.Arrays;
import java.util.stream.IntStream;

// Дано число, например, вот такое:
// int num = 12345;
//
// Проверьте, что все цифры этого числа больше нуля.
public class Task102 {
  public static void main(String[] args) {
    int num = 1234508;
    int[] b1 =
        IntStream.rangeClosed(0, String.valueOf(num).length() - 1)
            .map(x -> String.valueOf(num).charAt(x) - '0')
            .toArray();
    boolean found = false;

    for (int j : b1)
      if (j <= 0) {
        System.out.println(j + " не является положительным");
        found = true;
        break;
      }
    if (!found) System.out.println("Все цифры  массива положительные");
      Arrays.stream(b1)
              .filter(x -> x <= 0)
              .findFirst()
              .ifPresentOrElse(
                      x -> System.out.print("Не все цифры  массива положительные"),
                      () -> System.out.print("Все цифры  массива положительные")
              );
      System.out.println();
      IntStream.rangeClosed(0, String.valueOf(num).length() - 1)
              .map(x -> String.valueOf(num).charAt(x) - '0').filter(x -> x <= 0)
              .findFirst()
              .ifPresentOrElse(
                      x -> System.out.print("Не все цифры  массива положительные"),
                      () -> System.out.print("Все цифры  массива положительные")
              );
  }
  }

