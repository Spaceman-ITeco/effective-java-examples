package code.mu.java.tasker;

import java.util.Scanner;

// Дана переменная, содержащая температуру в градусах Цельсия:
// short tc = 25;
//
// Напишите программу, которая преобразует эту температуру в градусы Фарингейта.
public class Task70 {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Введите число от -273,15 до 1000000");
        double c = scanner.nextDouble();
        System.out.printf("В %s градусах Цельсия %s градусов Фарингейта", c, c*1.8+32);
    }
}
