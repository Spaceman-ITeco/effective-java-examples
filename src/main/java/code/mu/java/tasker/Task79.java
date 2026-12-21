package code.mu.java.tasker;

import java.util.Arrays;
import java.util.stream.IntStream;

// Дан массив с целыми числами:
// int[] arr = {1, 2, 3, 0, 4, 5};
//
// Выведите в консоль позицию первого нуля.
public class Task79 {
    public static void main(String[] args){
        int[] arr = {1, 2, 3, 0, 4, 5,0};
        for (int i = 0; i<arr.length;i++ )
            if(arr[i]==0)
            {System.out.printf("Первый ноль находится в позиции %d члена массива",i);
                break;}
        System.out.println();
        int index  = Arrays.stream(arr)
                .filter(i -> arr[i] == 0)
                .findFirst()
                .orElse(-1);
        System.out.println(index);

        index = IntStream.range(0, arr.length)
                .filter(i -> arr[i] == 0)   // i — индекс, arr[i] — значение
                .findFirst()
                .orElse(-1);                // -1, если нуля нет

        System.out.println(index);
    }
}
