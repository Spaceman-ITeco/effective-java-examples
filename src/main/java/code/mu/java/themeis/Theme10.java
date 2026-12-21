package code.mu.java.themeis;

import java.util.ArrayList;
import java.util.List;

public class Theme10 {
    public static void main(String[] args){
    int []    array1 = new int[] {1, 2, 3, 4, 5};
        int []   array2 = new int[] {5, 4, 3, 2, 1};
        List<Integer>  sumArray = test(array1, array2);
        System.out.println(sumArray);
    }
    static List<Integer> test(int [] aaa, int [] bbb) {List<Integer> result = new ArrayList<>(); for (int i=0; i< aaa.length;i++) { result.add(aaa[i] + bbb[i]); } return result; }

}
