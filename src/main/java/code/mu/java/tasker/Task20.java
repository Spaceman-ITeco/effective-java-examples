package code.mu.java.tasker;

// Дано целое число, содержащее количество килобайт:
// int kb = 35;
// Переведите это значение в байты.

public class Task20 {
    public static void main(String[] args){
        int kb = 35;
        long bytes = (long) kb * 1024;
        System.out.printf("В %d килобайт %d байт", kb, bytes);
    }
}
