package code.mu.java.tasker;

// Дано целое число, содержащее номер дня недели от 1 до 7:
// byte num = 1;
//
// Определите, эта переменная содержит выходной или будний день.

import java.util.Scanner;

public class Task69 {
    public static void main(String[] args){

        Scanner scanner = new Scanner(System.in);
        System.out.println("Введите целое число от 1 до 7.");
        byte day = scanner.nextByte();
        if (day ==6 || day ==7 )
            System.out.println("Выходной");
        else if (day >=1 && day <=5)
            System.out.println("Рабочий");
        else
            System.out.println("Дня недели с таким номером нет");

    }
}
