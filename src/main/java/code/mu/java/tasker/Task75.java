package code.mu.java.tasker;

import java.util.Arrays;
import java.util.stream.IntStream;

//Дан массив с целыми числами. Выведите в консоль только те числа, которые делятся на 5.
public class Task75 {
    public static void main(String[] args){
        int [] arr = IntStream.rangeClosed(1,100).toArray();
        Arrays.stream(arr).filter(x->x%5==0).forEach(y->System.out.print(y+" "));
        System.out.println();
        IntStream.rangeClosed(1,100).filter(x->x%5==0).forEach(x->System.out.print(x + " "));
    }
}
