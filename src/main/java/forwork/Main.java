package forwork;

import java.util.*;
import java.util.function.Function;

public class Main {
    public static void main(String[] args) {
        List<Integer> integers= Arrays.asList(1,2,3,4);
        System.out.println(integers.stream().filter(num->num++ + 2*3 <11).findFirst().orElse(10));
       
    }
}
