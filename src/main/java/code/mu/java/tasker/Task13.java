package code.mu.java.tasker;

import java.util.Scanner;

//Даны два целых числа. Найдите остаток от деления первого числа на второе.
public class Task13 {
    public static void main(String[] args){

        Scanner scanner = new Scanner(System.in);
        System.out.println("Введите первое целое число");
        int a = scanner.nextInt();
        Scanner scanner1 = new Scanner(System.in);
        System.out.println("Введите второе целое число");
        int b = scanner1.nextInt();

        System.out.printf("Остаток от деления числа %d на число %d равен %d", a,b, a%b);

    }
}
