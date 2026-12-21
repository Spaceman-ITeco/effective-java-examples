package code.mu.java.tasker;

// Дана строка:
// "123-456-789"
//
// Замените все дефисы на пробелы:
// "123 456 789"
public class Task80 {
    public static void main(String[] args){
        String s = "123-456-789";
        String s1 = s.replace("-", " ");
        System.out.println(s1);
        String result = s.chars()
                .map(c -> c == '-' ? ' ' : c)
                .collect(StringBuilder::new, StringBuilder::appendCodePoint, StringBuilder::append)
                .toString();

        System.out.println(result);
    }
}
