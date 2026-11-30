package forwork;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.util.Scanner;

public class InstantZP {
    public static void main(String[] args) {
        System.out.println("Введите целое число из БД");
        Scanner scanner = new Scanner(System.in);
      long bigint = Long.parseLong(scanner.nextLine());
      Instant instant = Instant.ofEpochMilli(bigint);
       LocalDateTime ldt = LocalDateTime.ofInstant(instant, ZoneOffset.UTC);
       System.out.println(ldt);

    }
}
