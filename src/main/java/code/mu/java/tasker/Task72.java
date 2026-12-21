package code.mu.java.tasker;

import java.util.stream.IntStream;

// Даны два целых числа:
// int num1 = 12;
// int num2 = 16;
//
// Выведите в консоль все общие делители этих чисел.
public class Task72 {
    public static void main(String[] args){
        int num1 = 12;
        int num2 = 16;

        for (int i = 1;i<=num1;i++)
            if(num1%i==0 && num2%i==0)
                System.out.print(i +" ");
        System.out.println();
        IntStream.range(1,num1).filter(x->num2%x==0&&num1%x==0).forEach(x ->System.out.print(x + " "));

    }
}
