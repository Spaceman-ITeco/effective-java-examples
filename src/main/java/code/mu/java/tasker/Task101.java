package code.mu.java.tasker;

import java.util.*;
import java.util.stream.IntStream;

//Дан массив со строками. Оставьте в этом массиве только те строки, которые заканчиваются на ".html".
public class Task101 {
    public static void main(String[] args){
        Random rnd = new Random(42);

        String[] files = IntStream.range(0, 20)
                .mapToObj(i -> "file" + i + (rnd.nextBoolean() ? ".html" : ".css"))
                .toArray(String[]::new);

        System.out.println(Arrays.toString(files));

        String[] finalFiles = files;
        files = IntStream.range(0, files.length).mapToObj(x-> finalFiles[x]).filter(j ->j.endsWith(".html" )).toArray(String[]::new);
        System.out.println(Arrays.toString(files));
        files = Arrays.stream(finalFiles)
                .filter(Objects::nonNull)          // если возможно null
                .filter(j -> j.endsWith(".html"))
                .toArray(String[]::new);
        System.out.println(Arrays.toString(files));
        files = IntStream.range(0, finalFiles.length)
                .mapToObj(x -> finalFiles[x])
                .filter(Objects::nonNull)
                .filter(j -> j.endsWith(".html"))
                .toArray(String[]::new);
        System.out.println(Arrays.toString(files));
        List<String> tmp = new ArrayList<>();
        for (String s : finalFiles) {
            if (s != null && s.endsWith(".html")) tmp.add(s);
        }
         files = tmp.toArray(new String[0]);
        System.out.println(Arrays.toString(files));
    }
}
