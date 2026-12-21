package code.mu.java.tasker;

import java.util.Arrays;

//Дан массив со строками. Выведите в консоль только те строки, которые начинаются на "http://".
public class Task81 {

    public static void main(String[] args){
        String[] words = {"http://Java", "JavaScript", "http://Python", "JavaFXhttp://", "http://C++"};

        String[] httpWords = Arrays.stream(words)
                .filter(s -> s.startsWith("http://"))
                .toArray(String[]::new);

        System.out.println(Arrays.toString(httpWords));
    }
}
