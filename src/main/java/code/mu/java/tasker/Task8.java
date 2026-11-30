package code.mu.java.tasker;

import java.util.Scanner;

//Дано целое число. Выведите в консоль сумму первой и последней цифры этого числа.
public class Task8 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Введите целое число: ");
        int n = sc.nextInt();
        int temp = Math.abs(n);
        while (temp >= 10) {
            temp /= 10;
        }
        int firstDigit = temp;
        int lastDigit = Math.abs(n % 10);
        System.out.print("Сумма первой и последней цифры числа " + n + " равна: " + (firstDigit + lastDigit) );
    }
}
