package code.mu.java.tasker;

// Дано целое число, содержащее количество мегабайт:
// int mb = 35;
//
// Переведите это значение в байты.
public class Task23 {public static void main(String[] args)
{
    int mb = 35;
    int b = mb * 1024 * 1024;
    System.out.print(b);
}
}
