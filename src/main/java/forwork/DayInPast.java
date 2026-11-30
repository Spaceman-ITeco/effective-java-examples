package forwork;

import java.time.LocalDate;
import java.util.Scanner;

public class DayInPast {
    public static void main(String[] args) {

        System.out.println("Введите целое число дней, сколько нужно вычесть из текущей даты. " +
                "Если надо получить дату в будущем, введите число со знаком минус");
        Scanner scanner = new Scanner(System.in);
        int day = Integer.parseInt(scanner.nextLine());

       System.out.println(LocalDate.now().minusDays(day));

    }
}
