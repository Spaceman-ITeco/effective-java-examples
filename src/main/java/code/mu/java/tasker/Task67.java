package code.mu.java.tasker;

import java.util.Arrays;
import java.util.stream.IntStream;

//С помощью цикла заполните массив четными числами из промежутка от 1 до 100.
public class Task67 {
    public static void main(String[] args){

        int j = 0;
        for (int i = 1; i<=100; i++)
        if(i%2==0)
            j = j+1;
        int [] arr = new int[j];
        int k = 0;
        for (int i = 1; i<=100; i++)
            if(i%2==0)
            { arr[k] = i;
                k= k+1;}
        System.out.println(Arrays.toString(Arrays.stream(arr).toArray()));
        int [] arr1 = IntStream.
                rangeClosed(1,101)
                .filter(x ->x%2==0)
                .toArray();
        System.out.println(Arrays.toString(arr1));


    }
}
