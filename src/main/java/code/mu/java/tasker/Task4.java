package code.mu.java.tasker;

import java.util.Scanner;
import java.util.stream.IntStream;

//Дано число. Проверьте, четное оно или нет.
public class Task4 {
  public static void main(String[] args){
      Scanner sc = new Scanner(System.in);

      System.out.print("Введите целое число: ");
      int n = sc.nextInt();
      IntStream.of(n)
              .mapToObj(x -> x + (x % 2 == 0 ? " четное число" : " нечетное число"))
              .forEach(System.out::println);
  }
}
