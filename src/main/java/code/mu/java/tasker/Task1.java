package code.mu.java.tasker;

//Дано число. Проверьте, отрицательное оно или нет. Выведите об этом информацию в консоль.

import java.util.Scanner;

public class Task1 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Введите целое число: ");
        int n = sc.nextInt();
        if (n<0)
            System.out.println(n + " отрицательное число");
        else System.out.println(n + " неотрицательное число");
    }
}
