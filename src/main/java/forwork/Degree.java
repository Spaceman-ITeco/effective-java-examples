package forwork;

import java.util.Scanner;

public class Degree {
    public static void main(String[] args){
        System.out.print("Введите любое целое число: ");
        Scanner scan = new Scanner(System.in);
        int n = scan.nextInt();
        double large;
        if(n%2==0)
            large = Math.pow(n,10);
        else
            large= Math.pow(n,3);
        System.out.println(large);

    }
}
