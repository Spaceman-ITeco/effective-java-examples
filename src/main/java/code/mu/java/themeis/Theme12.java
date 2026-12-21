package code.mu.java.themeis;

import java.util.Arrays;
import java.util.stream.IntStream;

// Дана строка:
// String str = "Hello";
//
// Выведите первый символ строки.
public class Theme12 {
    public static void main(String[] args){
        String str = "Hello";
        System.out.println(str.charAt(0));
    // Дана строка:
    // String str = "Java";
    //
    // Выведите последний символ строки.
        String java = "Java";
        System.out.println(java.charAt(java.length()-1));
    // Даны три строки:
    // String str1 = "I";
    // String str2 = "love";
    // String str3 = "Java";
    //
    // Сложите три строки через пробел.
        String str1 = "I";
        String str2 = "love";
        String str3 = "Java";
        String str4 = str1.concat(" " + str2).concat(" " + str3);
        System.out.println(str4);
    // Даны две переменные:
    // String name = "Anna";
    // String age = "25";
    //
    // Создайте строку в формате: "Name: Anna, Age: 25".
        String name = "Anna";
        String age = "25";
        System.out.printf("Name: %s, Age: %s",name,age);
        System.out.println();
    // Дана строка:
    // String numberStr = "12345";
    //
    // Преобразуйте строку в целое число.
        String numberStr = "12345";
        int num = Integer.parseInt(numberStr);
        System.out.println(num);
    // Даны две строки с целыми числами:
    // String str1 = "10";
    // String str2 = "20";
    //
    // Найдите сумму чисел.
        str1 = "10";
        str2 = "20";
        int sum = Integer.parseInt(str1) + Integer.parseInt(str2);
        System.out.println(sum);
    // Даны две строки с дробными числами:
    // String str1 = "3.14";
    // String str2 = "2.71";
    //
    // Найдите сумму чисел.
        str1 = "3.14";
        str2 = "2.71";
        double sumDouble =  Double.parseDouble(str1) + Double.parseDouble(str2);
        System.out.println(sumDouble);
    // Дана строка:
    // String str = "apple,banana,cherry";
    //
    // Разделите строку по запятой и получите первый элемент.
        str = "apple,banana,cherry";
        String [] strings = str.split(",");
        System.out.println(strings[0]);
    // Даны две переменные:
    // String product = "Laptop";
    // int price = 99999;
    //
    // Создайте строку в формате: "Product: Laptop, Price: 99999$".
        String product = "Laptop";
        int price = 99999;
        System.out.printf("Product: %s, Price: %s",product,price);
        System.out.println();
    // Дана строка:
    // String str = "Programming";
    //
    // Выведите третий и седьмой символы строки через дефис.
        str = "Programming";
        System.out.println(str.charAt(2) + "-" + str.charAt(6));
    // Даны три строки:
    // String str1 = "John";
    // String str2 = "Doe";
    // String str3 = "25";
    //
    // Создайте строку в формате: "User: John Doe, Years: 25".
        str1 = "John";
        str2 = "Doe";
        str3 = "25";
        System.out.printf("User: %s %s, Years: %s",str1,str2,str3);
        System.out.println();
    // Дана строка с числами:
    // String numbers = "10,20,30,40,50";
    //
    // Найдите сумму чисел в строке.
        String numbers = "10,20,30,40,50";
        String [] arrStr = numbers.split(",");
        int sum1 = 0;
        for (String s : arrStr) sum1 = sum1 + Integer.parseInt(s);
            System.out.println(sum1);

        int  arrSum = Arrays.stream(arrStr).mapToInt(Integer::parseInt).sum();

        System.out.println(arrSum);
        arrSum = Arrays.stream(numbers.split(","))
                .mapToInt(Integer::parseInt)
                .sum();

        System.out.println(arrSum);
    }
}
