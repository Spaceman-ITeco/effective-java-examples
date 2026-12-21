package code.mu.java.themeis;

public class Theme6 {
    public static void main(String[] args){
    int    number = 12345;
     int   digitSum = test(number);
     System.out.println(digitSum);
    }
    static int test(int aaa) { int sum = 0; int num = aaa; while (num > 0) { sum += num % 10; num /= 10; } return sum; }
}
