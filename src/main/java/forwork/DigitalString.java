package forwork;

import java.util.Scanner;

public class DigitalString {
    public static void main(String[] args){
        System.out.print("Введите любую строку: ");
        Scanner scan = new Scanner(System.in);
        String str = scan.nextLine();
        int count1 = str.length() - str.replace(String.valueOf(1), "").length();
        System.out.println("Количество вхождений 1: " + count1);
        int count2 = str.length() - str.replace(String.valueOf(2), "").length();
        System.out.println("Количество вхождений 2: " + count2);
        int count3 = str.length() - str.replace(String.valueOf(3), "").length();
        System.out.println("Количество вхождений 3: " + count3);
    }
}
