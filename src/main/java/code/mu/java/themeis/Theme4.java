package code.mu.java.themeis;



import java.util.List;

import static java.lang.System.in;

public class Theme4 {
    public static void main(String[] args){
        List<Integer> list = List.of(1, 2, 3, 4, 5);
      int  total = test(list);
      System.out.println(total);
    }
    static int test(List<Integer> aaa) {
        int sum = 0;
        for (int num : aaa) {
            sum += num;
        }
        return sum;
    }
}
