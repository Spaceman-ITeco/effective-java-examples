package code.mu.java.tasker;

import java.util.Arrays;
import java.util.stream.IntStream;

//Дан массив с целыми числами. Проверьте, что все числа из этого массива содержат в себе цифру 3.
public class Task110 {
    public static void main(String[] args){
        int [] arr = {73, 32, 74, 22};
        boolean allContain3 = true;

        for (int c : arr) {
            boolean contains3 = String.valueOf(c).chars()
                    .anyMatch(ch -> ch == '3');

            if (!contains3) {
                allContain3 = false;
                System.out.println("В числе " + c + " нет цифры 3");
                break;   // дальше проверять нет смысла — уже не «все»
            }
        }

        System.out.println(allContain3
                ? "Все числа содержат цифру 3"
                : "Не все числа содержат цифру 3");
         allContain3 = Arrays.stream(arr)
                .allMatch(c -> String.valueOf(c).chars().anyMatch(ch -> ch == '3'));

        System.out.println(allContain3
                ? "Все числа содержат цифру 3"
                : "Не все числа содержат цифру 3");
    }
}
