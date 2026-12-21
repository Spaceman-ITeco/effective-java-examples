package code.mu.java.themeis;

import java.util.ArrayList;
import java.util.List;

public class Theme8 {
    public static void main(String[] args){
     List<Integer> numbers = List.of(10, 5, 8, 15, 3);
      int  maximum = test(numbers);
      System.out.println(maximum);
    }
    static int test(List<Integer> aaa) { int max = aaa.get(0); for (int num : aaa) { if (num > max) { max = num; } } return max; }
}
