package code.mu.java.tasker;

import java.util.Scanner;

//Даны два слова. Проверьте, что первые буквы этих слов совпадают.
public class Task5 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Введите первую строку: ");
        String index1 = sc.nextLine();
        Scanner sc1 = new Scanner(System.in);
        System.out.print("Введите вторую строку: ");
        String index2 = sc1.nextLine();
        if(index1.charAt(0)==index2.charAt(0))
        System.out.print("первые символы строк совпадают: " + index1.charAt(0));
        else
            System.out.print("первые символы строк не совпадают: " + index1.charAt(0)
            +" и " +index2.charAt(0));
    }
}
