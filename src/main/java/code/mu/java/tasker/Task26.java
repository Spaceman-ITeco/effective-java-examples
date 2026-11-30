package code.mu.java.tasker;

// Даны три строки:
// String str1 = "123";
// String str2 = "456";
// String str3 = "789";
//
// Сложите значения этих строк как целые числа.
public class Task26 {
    public static void main(String[] args){
        String str1 = "123";
        String str2 = "456";
        String str3 = "789";
        int n = Integer.parseInt(str1) + Integer.parseInt(str2) + Integer.parseInt(str3);
        System.out.println(n);
    }
}
