package code.mu.java.tasker;

// Дано число:
// int num = 12345;
//
// Найдите сумму первой и последней цифры этого числа.
public class Task45 {
    public static void main(String[] args){
        int num = 12345;
        String s = Integer.toString(Math.abs(num));
        int firstLast = Integer.parseInt(String.valueOf(s.charAt(0))) + Integer.parseInt(String.valueOf(s.charAt(s.length()-1)));
        System.out.println(firstLast);
    }
}
