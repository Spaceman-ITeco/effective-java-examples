package code.mu.java.tasker;

// Дана некоторая переменная с числом:
// int num = 5;
//
// Сделайте строку, содержащую столько нулей, сколько указано в переменной. В нашем случае получится
// такая строка:
// "00000"

import java.util.Random;

public class Task104 {
    public static void main(String[] args){

        Random rnd = new Random();
        int num = rnd.nextInt(1, 101);
        StringBuilder a = new StringBuilder();
        a.append("0".repeat(Math.max(0, num)));
        System.out.println(a);

    }
}
