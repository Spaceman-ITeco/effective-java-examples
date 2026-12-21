package code.mu.java.tasker;

import java.util.Arrays;
import java.util.Random;

// Дан массив с целыми числами. Выведите в консоль числа, состоящие более чем из трех цифр.
public class Task99 {
  public static void main(String[] args) {
    Random rnd = new Random();
    int[] arr = rnd.ints(10, -1500, 1500).toArray();
    for (int j : arr)
      if (j > 999 ||j<-999) {
    System.out.print(j + " ");}
    System.out.println();
    Arrays.stream(arr).filter(x ->x > 999 ||x<-999).forEach(x ->System.out.print(x + " "));
    System.out.println();
    Arrays.stream(arr)
            .filter(n -> Integer.toString(n).replace("-", "").length() > 3)
            .forEach(x ->System.out.print(x + " "));
  }
}
