package forwork.lesson7.task1;

import java.util.Arrays;
import java.util.List;
import java.util.stream.IntStream;

public class GenericBasic{
    public static void main(String[] args){

List<Integer> list = List.of(1,2,3,4,7,11,22,33,6,13,7);
        int[] filteredList = countOddElements(list);
        int[] simpleNumberCount = countSimpleElements(list);
        System.out.println(Arrays.toString(filteredList));
        System.out.println(Arrays.toString(simpleNumberCount));
    }

    public static int[] countOddElements(List<Integer> typeList ){
        final int[] count = {0};
        typeList.forEach(element ->{
                if(element % 2 != 0)
                    count[0]++;
        });
        return count;
    }

    public static int[] countSimpleElements(List<Integer> typeList )
    { final int[] count = {0};
        typeList.forEach(element ->{
         if (element>1 && IntStream.rangeClosed(2, (int) Math.sqrt(element))
                 .noneMatch(n -> (element % n == 0)))
             count[0]++;



        });
        return count;
    }

}
