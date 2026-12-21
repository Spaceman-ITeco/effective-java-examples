package code.mu.java.themeis;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;

// Дана строка:
// String date = "2023-12-31";
//
// Преобразуйте строку в формат: "31.12.2023".
public class Theme13 {
    public static void main(String[] args){
        String date = "2023-12-31";
        LocalDate localDate = LocalDate.parse(date);
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd.MM.yyyy");
        System.out.println(localDate.format(fmt));
    // Даны две строки:
    // String firstName = "anna";
    // String lastName = "smith";
    //
    // Создайте строку с инициалами в верхнем регистре: "A.S.".
        String firstName = "anna";
        String lastName = "smith";
        System.out.println(firstName.toUpperCase().charAt(0)+"."+lastName.toUpperCase().charAt(0)+".");
    // Дана строка с температурой:
    // String temperature = "23.5";
    //
    // Преобразуйте в целое число (округлив) и добавьте символ градуса: "24°C".
        String temperature = "23.5";
        int t = (int)Math.ceil(Double.parseDouble(temperature));
        System.out.println(t+ "\u00B0C");
    // Дана строка с ФИО:
    // String fullName = "Ivanov Ivan Ivanovich";
    //
    // Поменяйте местами имя и фамилию: "Ivan Ivanov".
        String fullName = "Ivanov Ivan Ivanovich";
        String [] nameArr = fullName.split(" ");
        String [] nameArr1 = {nameArr[1],nameArr[0]};
        System.out.println(nameArr[1] + " "+nameArr[0]);
        System.out.println(Arrays.toString(nameArr1));
    // Дана строка с процентом:
    // String percent = "75.5";
    //
    // Преобразуйте в дробное число и увеличьте на 10%.
        String percent = "75.5";
        System.out.println(Double.parseDouble(percent)*1.1);
    // Дана строка с датой и временем:
    // String datetime = "2023-12-31 23:59:59";
    //
    // Разделите на дату и время, и выведите в формате: "Date: 31.12.2023, Time: 23:59".
        String datetime = "2023-12-31 23:59:59";
        String [] dateTime = datetime.split(" ");
        LocalDate localDate1 = LocalDate.parse(dateTime[0]);
        System.out.println(localDate1.format(fmt));
        LocalTime time = LocalTime.parse(dateTime[1],
                DateTimeFormatter.ofPattern("HH:mm:ss"));
        System.out.println(time);
        System.out.printf("Date: %s, Time: %s",localDate1.format(fmt),time);

  }
}
