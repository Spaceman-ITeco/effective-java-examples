package code.mu.java.tasker;

// Дано целое число, содержащее количество байт:
// int b = 3535645778;
//
// Переведите это значение в гигабайты, мегабайты и килобайты.

public class Task31 {
    public static void main(String[] args){

        long b = 3535645778L;

        System.out.printf("%f байт это %f килобайт, %f мегабайт, %f гигабайт", (double)b, (double)b/1024,(double)b/(1024*1024),(double)b/(1024*1024*1024));
    }
}
