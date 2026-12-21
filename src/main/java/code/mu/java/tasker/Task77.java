package code.mu.java.tasker;

// Дан символ:
// char chr = 'a';
//
// Узнайте, в каком регистре этот символ: в верхнем или нижнем.
public class Task77 {public static void main(String[] args){
    char c = 'a';

    if (Character.isUpperCase(c)) {
        System.out.println("ВЕРХНИЙ");
    } else if (Character.isLowerCase(c)) {
        System.out.println("нижний");
    } else if (Character.isTitleCase(c)) {
        System.out.println("Заглавный (title case)");   // редко, например 'ǅ'
    } else {
        System.out.println("Без регистра");             // цифра, пробел, '!', '中'
    }
}}
