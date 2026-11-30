package code.mu.java.tasker;

//Дана строка. Если в этой строке более одного символа, выведите в консоль предпоследний символ этой строки.

import java.util.Scanner;

public class Task12 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Введите какую-нибудь строку: ");
        String s = sc.nextLine();
        if (s.length()>1)
            System.out.println(s.substring(s.length()-2,s.length()-1));
        else
            System.out.println("слишком короткая строка");
    }
}
