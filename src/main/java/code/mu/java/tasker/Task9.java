package code.mu.java.tasker;

import java.util.Scanner;

//Дано целое число. Выведите количество цифр в этом числе.
public class Task9 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Введите целое число: ");
        int n = sc.nextInt();
        String nString = String.valueOf(Math.abs(n));
        System.out.printf("Количество цифр в числе %d равно %d", n, nString.length());
    }
}
