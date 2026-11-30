package code.mu.java.tasker;

import java.util.Scanner;

//Дано целое число. Выведите в консоль последнюю цифру этого числа.
public class Task7 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Введите целое число: ");
        int n = sc.nextInt();
        String nString = String.valueOf(n);
        System.out.print("последняя цифра: " + nString.substring(nString.length()-1) );
    }
    }
