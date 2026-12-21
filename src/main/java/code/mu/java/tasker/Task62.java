package code.mu.java.tasker;

// Дан массив с датой:
// String[] arr = {"2025", "12", "31"};
//
// Из элементов этого массива соберите дату в следующем формате:
// "31-12-2025"

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class Task62 {
    public static void main(String[] args){
        String[] arr = {"2025", "12", "31"};
        String string = arr[2] + "-" + arr[1] + "-" + arr[0];
        System.out.println(string);
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd-MM-yyyy");
        LocalDate date = LocalDate.parse(string, fmt);

        System.out.println(date.format(fmt));

        LocalDate date1 = LocalDate.of(
                Integer.parseInt(arr[0]),   // год
                Integer.parseInt(arr[1]),   // месяц
                Integer.parseInt(arr[2])    // день
        );

        System.out.println(date1.format(DateTimeFormatter.ofPattern("dd-MM-yyyy")));// 31-12-2025

        List<String> reversed = new ArrayList<>(List.of(arr));
        Collections.reverse(reversed);

        String result = String.join("-", reversed);
        System.out.println(result);   // 31-12-2025
        result = IntStream.range(0, arr.length)
                .map(i -> arr.length - 1 - i)          // 2, 1, 0
                .mapToObj(i -> arr[i])
                .collect(Collectors.joining("-"));

        System.out.println(result);
        int[] order = {2, 1, 0};   // индексы в нужном порядке

        StringBuilder sb = new StringBuilder();
        for (int i : order) {
            if (sb.length() > 0) sb.append('-');
            sb.append(arr[i]);
        }
        System.out.println(sb);   // 31-12-2025
    }
}
