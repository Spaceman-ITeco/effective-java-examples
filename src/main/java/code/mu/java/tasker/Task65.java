package code.mu.java.tasker;

// Дана строка:
// String str = "12345";
//
// Получите первый и последний символ этой строки в следующем виде:
// String "15";

public class Task65 {
    public static void main(String[] args){
        String str = "12345";
        String s = str.charAt(0) + String.valueOf(str.charAt(str.length()-1));
        System.out.println(s);
    }
}
