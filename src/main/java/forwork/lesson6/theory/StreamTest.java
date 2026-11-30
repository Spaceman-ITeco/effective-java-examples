package forwork.lesson6.theory;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class StreamTest {
    public static void main(String[] args){
        IntStream.of(50,60,70,80,90,100)
                .filter(x->x<90)
                .map(x->x+10)
                .limit(3)
                .forEach(System.out::println);
        int [] arr = {50,60,70,80,90,100};
        int count = 0;
        for (int x : arr)
        { if (x>= 90) continue;
            x +=10;
            count++;
            if (count > 3) break;
            System.out.println(x);

        }

        Stream.iterate(1, x -> x * 3)
                .limit(6)
                .forEach(System.out::println);
        int n = 9;
        IntStream.range(0,n)
                .filter(x ->x%2==0)
                .map(x-> x*x*x)
                .forEach(System.out::println);

        Stream.of(2,3,0,1,3)
                .flatMapToInt(x-> IntStream.range(0,x))
                .forEach(System.out::println);
        List<String> stringList = new ArrayList<>();
        stringList.add("1");
        stringList.add("++");
        List<String> stringList1 = new ArrayList<>();
        stringList1.add("6");
        stringList1.add("99");
        joinGroup(stringList,stringList1);
        System.out.println(stringList);
    }

    public static <Type> List<Type> joinGroup(List<Type> group1, List<Type> group2)
    {
        group1.addAll(group2);
        return group1;
    }

}
