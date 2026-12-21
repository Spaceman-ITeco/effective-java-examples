package code.mu.java.themeis;

import java.util.HashSet;
import java.util.Set;

public class Theme11 {
    public static void main(String[] args){
        Set<Integer>    numbers = Set.of(1, 2, 3, 4, 5, 6, 7, 8);
        Set<Integer>  evenNumbers = test(numbers);
        System.out.println(evenNumbers);
    }
    static Set<Integer> test(Set<Integer> aaa) { Set<Integer> result = new HashSet<>(); for (int num : aaa) { if (num % 2 == 0) { result.add(num); } } return result; }

}
