package code.mu.java.themeis;

import java.util.Arrays;
import java.util.stream.IntStream;

// Дан массив:
// var xxx = new Integer[10];
//
// С помощью цикла заполните этот массив целыми числами от 1 до 10.
public class Theme1 {
    public static void main(String[] args){
        var xxx = new Integer[10];

        for (int j=0;j<xxx.length;j++)
            xxx[j] = j+1;
        System.out.println(Arrays.toString(xxx));

        var arr2 = new Integer[10];

      arr2 = IntStream.rangeClosed(1, 10).boxed().toArray(Integer[]::new);

        System.out.println(Arrays.toString(arr2));
    }
}
