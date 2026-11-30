package code.mu.java.tasker;

import java.util.Scanner;
import java.util.stream.IntStream;

//Напишите код, который выведет первые N степеней двойки.
public class Task25 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Введите небольшую целую степень числа 2: ");

        int n = sc.nextInt();
        for (int i=1;i<=n;i++)
            System.out.println("Два в степени " + i + " равно " + Math.pow(2,i));
        IntStream.rangeClosed(1, n)
                .forEach(j -> System.out.print(Math.pow(2,j) + " "));
    }
}
