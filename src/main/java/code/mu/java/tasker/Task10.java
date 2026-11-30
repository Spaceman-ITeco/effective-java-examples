package code.mu.java.tasker;

import java.util.Scanner;

//Даны два целых числа. Проверьте, что первые цифры этих чисел совпадают.
public class Task10 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Введите первое целое число: ");
        int n = sc.nextInt();
        int temp = Math.abs(n);
        while (temp >= 10) {
            temp /= 10;
        }
        int firstDigit = temp;

        Scanner sc1 = new Scanner(System.in);
        System.out.print("Введите второе целое число: ");
        int n1 = sc1.nextInt();
        int temp1 = Math.abs(n1);
        while (temp1 >= 10) {
            temp1 /= 10;
        }
        int firstDigit1 = temp1;


        System.out.printf("Первые цифры числа %d и числа %d ", firstDigit,firstDigit1);
        System.out.printf("Равны: %s%n", firstDigit1 == firstDigit);
    }
}
