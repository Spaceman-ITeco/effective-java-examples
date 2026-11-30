package code.mu.java.tasker;

import java.util.Scanner;

// Дана строка. Выведите в консоль длину этой строки.
public class Task2 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Введите строку: ");
        String n = sc.nextLine();
        System.out.print("Длина строки: " + n.length());
    }
}
