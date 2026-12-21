package code.mu.java.tasker;

// Дана строка:
// "abcdef"
//
// Получите три последних символа этой строки:
// "def"
public class Task83 {
    public static void main(String[] args){
        String s = "abcdef";
        System.out.print(s.substring(s.length()-3));
        System.out.println();
        String last = s.chars()
                .skip(s.length()-3)
                .collect(StringBuilder::new, StringBuilder::appendCodePoint, StringBuilder::append).toString();
        System.out.println(last);
        s.chars()
                .mapToObj(c -> String.valueOf((char) c))
                .skip(s.length()-3).forEach(System.out::print);
    }
}
