package code.mu.java.tasker;

import java.util.Arrays;
import java.util.Locale;
import java.util.stream.Collectors;

// Дана строка:
// String str = "abcde";
//
// Получите массив символов этой строки:
// char[] {'a', 'b', 'c', 'd', 'e'}
public class Task113 {
    public static void main(String[] args){
        String str = "abcde";
        char [] chars = str.toCharArray();
        System.out.println(Arrays.toString(chars));

    // Дана строка в формате:
    // "kebab-case"
    //
    // Преобразуйте ее в формат:
    // "snake_case"
    String kebab = "kebab-case";

        String snake = kebab.replace('-', '_');

        System.out.println(snake);   // kebab_case
    // Дана строка в формате:
    // "snake_case"
    //
    // Преобразуйте ее в формат:
    // "camelCase"
        String snakeCase = "snake_case";

        String[] parts = snakeCase.split("_");
        StringBuilder camel = new StringBuilder(parts[0]);

        for (int i = 1; i < parts.length; i++) {
            camel.append(Character.toUpperCase(parts[i].charAt(0)))
                    .append(parts[i].substring(1));
        }

        System.out.println(camel);
    // Дана строка в формате:
    // "camelCase"
    //
    // Преобразуйте ее в формат:
    // "snake_case"
        String camel1 = "camelCase";

        String snake1 = camel1.replaceAll("([a-z0-9])([A-Z])", "$1_$2")
                .toLowerCase(Locale.ROOT);

        System.out.println(snake1);
        snake1 = camel1.replaceAll("([a-z])([A-Z])", "$1_$2")
                .replaceAll("([A-Z]+)([A-Z][a-z])", "$1_$2")
                .toLowerCase(Locale.ROOT);
        System.out.println(snake1);
        System.out.println(toSnake("camelCase"));
        snake = camel.chars()
                .mapToObj(c -> Character.isUpperCase(c)
                        ? "_" + Character.toLowerCase((char) c)
                        : String.valueOf((char) c))
                .collect(Collectors.joining());

        System.out.println(snake);   // camel_case
    }
    public static String toSnake(String camel) {
        if (camel == null || camel.isEmpty()) return camel;

        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < camel.length(); i++) {
            char c = camel.charAt(i);
            if (Character.isUpperCase(c)) {
                if (i > 0) sb.append('_');
                sb.append(Character.toLowerCase(c));
            } else {
                sb.append(c);
            }
        }
        return sb.toString();
    }
}
