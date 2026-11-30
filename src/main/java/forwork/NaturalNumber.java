package forwork;

import java.util.Scanner;
import java.util.stream.IntStream;

public class NaturalNumber {
    public static void main(String[] args){
        System.out.print("Введите любое целое число: ");
        Scanner scan = new Scanner(System.in);
        int n = scan.nextInt();
        System.out.println(IntStream.range(1, n)
                .filter(x -> x % 2 != 0 &&  x % 3 != 0 && x % 5 != 0)
                .count());
        int count = 1;
        int y = 0;
        while (count < n ){
            if (count % 2 !=0 && count % 3 !=0 && count % 5 !=0){
                y++;
            }
            count++;
        }
        System.out.println(y);
    }
}
