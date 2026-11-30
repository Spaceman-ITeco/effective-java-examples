package code.mu.java.tasker;


import java.util.Scanner;

//Даны два слова. Проверьте, что последняя буква первого слова совпадает с первой буквой второго слова.
public class Task32 {
    public static void main(String[] args){
        Scanner sn = new Scanner(System.in);
        System.out.println("Введите первое слово ");
        String word1 = sn.nextLine();
        Scanner sn1 = new Scanner(System.in);
        System.out.println("Введите второе слово ");
        String word2 = sn1.nextLine();

        if(word1.charAt(0) == word2.charAt(word2.length() - 1))
        System.out.println("В слове первая буква " + word1 + " совпадает с последней буквой слова " + word2 );

        else
        System.out.println(word1.charAt(0) + " не " + word2.charAt(word2.length() - 1));

    }
}
