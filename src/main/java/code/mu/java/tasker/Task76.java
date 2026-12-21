package code.mu.java.tasker;


// Дана строка:
// "abcdef"
//
// Получите первых три символа этой строки:
// "abc"
public class Task76 {
    public static void main(String[] args){
        String s = "abcdef";
        System.out.print(s.substring(0,3));
        System.out.println();
        String first = s.chars()
                .limit(3)
                .collect(StringBuilder::new, StringBuilder::appendCodePoint, StringBuilder::append).toString();
        System.out.println(first);

        s.chars()
                .mapToObj(c -> String.valueOf((char) c))
                .limit(3).forEach(System.out::print);
    }
}
