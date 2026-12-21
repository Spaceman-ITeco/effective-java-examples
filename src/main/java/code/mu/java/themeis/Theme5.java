package code.mu.java.themeis;

import java.util.ArrayList;
import java.util.List;

public class Theme5 {
    public static void main(String[] args){
        List<Integer>    list1 = List.of(1, 2, 3, 4, 5);
        List<Integer> list2 = List.of(3, 4, 5, 6, 7);
        List<Integer> intersection = test(list1, list2);
        System.out.println(intersection);
    }
    static List<Integer> test(List<Integer> aaa, List<Integer> bbb) {
        List<Integer> result = new ArrayList<>();
        for (int item : aaa) {
            if (bbb.contains(item)) {
                result.add(item);
            }
        }
        return result;
    }
}
