package code.mu.java.tasker;

//Дан массив со числами. Проверьте, что все элементы этого массива являются положительными числами.

import java.util.Arrays;
import java.util.Random;

public class Task95 {public static void main(String[] args){
    Random rnd = new Random();

// 10 случайных int в диапазоне [-10, 100)
    int[] arr = rnd.ints(10, -10, 100).toArray();

    System.out.println(Arrays.toString(arr));
    boolean found = false;

    for (int j : arr)
        if (j <= 0)
        {System.out.println(j + " не является положительным");
        found = true;break;}
    if (!found) System.out.println("Все цифры  массива положительные");

    Arrays.stream(arr)
            .filter(x -> x <= 0)
            .findFirst()
            .ifPresentOrElse(
                    x -> System.out.print("Не все цифры  массива положительные"),
                    () -> System.out.print("Все цифры  массива положительные")
            );

}}
