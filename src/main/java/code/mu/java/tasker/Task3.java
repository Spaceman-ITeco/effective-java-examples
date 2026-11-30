package code.mu.java.tasker;

//Дана строка. Выведите в консоль последний символ строки.

import java.util.Scanner;
public class Task3 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Введите строку: ");
        String n = sc.nextLine();
        System.out.print("последний символ строки: " + n.substring(n.length()-1));
    }
}
