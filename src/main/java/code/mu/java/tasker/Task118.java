package code.mu.java.tasker;

// Дано некоторое целое число:
// int num = 12;
//
// Преобразуйте его в двоичную систему.

public class Task118 {
    public static void main(String[] args){
        int num = 12;
        String bin = Integer.toBinaryString(num);

        System.out.println(bin);
    }
}
