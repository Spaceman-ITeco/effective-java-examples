package forwork.lesson7.task2;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class Swap {
    public static void main(String[] args){
        test();
    }
    public static final <T> void swap (T[] a, int i, int j) {
        T t = a[i];
        a[i] = a[j];
        a[j] = t;
    }

    public static final <T> void swap (List<T> l, int i, int j) {
        Collections.<T>swap(l, i, j);
    }

    private static  void test() {
        String [] a = {"Hello", "Goodbye","I'll be back"};
        swap(a, 2, 1);
        System.out.println("a:"+ Arrays.toString(a));
        List<String> l = new ArrayList<String>(Arrays.asList(a));
        swap(l, 2, 0);
        System.out.println("l:"+l);
    }
}
