package forwork;

import java.util.Scanner;

public class DeleteWhitespace {public static void main(String[] args){
    System.out.print("Введите любую строку: ");
    Scanner scan = new Scanner(System.in);
    String str = scan.nextLine();
    String result = str.trim().replaceAll("\\s+", " ");
    System.out.println(result);
}}
