package forwork;

import java.util.Scanner;

public class NaturalNumberOperations {
    public static void main(String[] args)
    {
    System.out.print("Введите любое целое число: ");
    Scanner scan = new Scanner(System.in);
    int n = scan.nextInt();
    if(n<0)
        n= -n;
    String str = Integer.toString(n);
int length = str.length();
System.out.println("Число цифр в числе " + length);
int sum=0;
int m = n;
        while(n != 0){
            //Суммирование цифр числа
            sum += (n % 10);
            n/=10;
        }
        System.out.println("Сумма цифр числа " + sum);

        n = m;
        int mult = 1;

        while(n != 0){
            //Суммирование цифр числа
            mult *= (n % 10);
            n/=10;
        }
        System.out.println("Произведение цифр числа " + mult);

        double average = (double) sum /length;
        System.out.println("Среднее арифметическое цифр числа " + average);

        int sqr =0;
        int cube = 0;
        n = m;
        while(n != 0){
            //Суммирование квадратов цифр числа
            sqr += (int) Math.pow((n % 10),2);
            cube += (int) Math.pow((n % 10),3);
            n/=10;
        }
        System.out.println("Сумма квадратов цифр числа " + sqr);
        System.out.println("Сумма кубов цифр числа " + cube);


}
}
