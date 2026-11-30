package forwork;

import org.apache.poi.hssf.usermodel.HSSFRow;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;

import java.io.*;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;

import static forwork.CreateRegistryExcel.*;

public class RNKEobpo {
  public static void main(String[] args) throws IOException {
    {
      SimpleDateFormat sdfDate = new SimpleDateFormat("dd.MM.yyyy"); // dd/MM/yyyy
      Date now = new Date();
      Calendar cal = GregorianCalendar.getInstance();
      cal.setTime(now);
      String strDate = sdfDate.format(cal.getTime());
      SimpleDateFormat nameDate = new SimpleDateFormat("ddMMyyyyHHmm");
      String nameDateStr = nameDate.format(cal.getTime());
      String filename = "src/main/java/forwork/files/"
      + "993001_001_004_" + nameDateStr + ".23221z" + ".xls";
      HSSFWorkbook workbook = new HSSFWorkbook();
      HSSFSheet sheet = workbook.createSheet(strDate);

      HSSFRow rowhead = sheet.createRow((short) 0);
      rowhead.createCell(0).setCellValue("Номер п/п");
      rowhead.createCell(1).setCellValue("Код организации");
      rowhead.createCell(2).setCellValue("Фамилия");
      rowhead.createCell(3).setCellValue("Имя");
      rowhead.createCell(4).setCellValue("Отчество");
      rowhead.createCell(5).setCellValue("Пол");
      rowhead.createCell(6).setCellValue("Страна");
      rowhead.createCell(7).setCellValue("Индекс");
      rowhead.createCell(8).setCellValue("Регион");
      rowhead.createCell(9).setCellValue("Район");
      rowhead.createCell(10).setCellValue("Город");
      rowhead.createCell(11).setCellValue("Населенный пункт");
      rowhead.createCell(12).setCellValue("Улица");
      rowhead.createCell(13).setCellValue("Дом");
      rowhead.createCell(14).setCellValue("Корпус");
      rowhead.createCell(15).setCellValue("Квартира");
      rowhead.createCell(16).setCellValue("Тип паспорта");
      rowhead.createCell(17).setCellValue("Серия паспорта");
      rowhead.createCell(18).setCellValue("Номер паспорта");
      rowhead.createCell(19).setCellValue("Код подразделения");
      rowhead.createCell(20).setCellValue("Когда выдан");
      rowhead.createCell(21).setCellValue("Кем выдан");
      rowhead.createCell(22).setCellValue("Дата рождения");
      rowhead.createCell(23).setCellValue("Место рождения");
      rowhead.createCell(24).setCellValue("Гражданство");
      rowhead.createCell(25).setCellValue("Телефон домашний");
      rowhead.createCell(26).setCellValue("Телефон служебный");
      rowhead.createCell(27).setCellValue("Телефон мобильный");
      rowhead.createCell(28).setCellValue("Адрес электронной почты");
      rowhead.createCell(29).setCellValue("Контрольная информация");
      rowhead.createCell(30).setCellValue("Имя в латинской транскрипции");
      rowhead.createCell(31).setCellValue("Фамилия в латинской транскрипции");
      rowhead.createCell(32).setCellValue("ИНН");
      rowhead.createCell(33).setCellValue("СНИЛС");
      rowhead.createCell(34).setCellValue("Тип доп. УЛ");
      rowhead.createCell(35).setCellValue("Серия доп. УЛ");
      rowhead.createCell(36).setCellValue("Номер доп. УЛ");
      rowhead.createCell(37).setCellValue("Кем выдано доп. УЛ");
      rowhead.createCell(38).setCellValue("Дата выдачи доп. УЛ");
      rowhead.createCell(39).setCellValue("Дата истечения срока действия доп. УЛ");
      rowhead.createCell(40).setCellValue("Стаж");
      rowhead.createCell(41).setCellValue("Общий стаж");
      rowhead.createCell(42).setCellValue("Заявленный доход");
      rowhead.createCell(43).setCellValue("Офис доставки карты");

      int obpo = 23221; // 2345678;//

      int d = (int) (Math.random() * 1);
      for (int i = 1; i < 3 + d; i++) {
        String lastName = usingRandomString();
        String firstName = usingRandomString();
        String middleName = usingRandomString();
        String seriaDoc = getRandomSeriaDoc();
        String passportNumber = getRandomPassportNumber();

        HSSFRow row = sheet.createRow((short) i);

        row.createCell(0).setCellValue(i);
        row.createCell(1).setCellValue("23221z");
        row.createCell(2).setCellValue(lastName);
        row.createCell(3).setCellValue(firstName);
        row.createCell(4).setCellValue(middleName);
        row.createCell(5).setCellValue(getSex());
        row.createCell(6).setCellValue("Россия");
        row.createCell(7).setCellValue(getRandomPassportNumber());
        row.createCell(8).setCellValue("Рязанская область");
        row.createCell(9).setCellValue("Ряжский");
        row.createCell(10).setCellValue("Ряжск");
        row.createCell(11).setCellValue("Ряжск");
        row.createCell(12).setCellValue("Владимировка");
        row.createCell(13).setCellValue(getRandomSeriaDoc());
        row.createCell(14).setCellValue(getRandomSeriaDoc());
        row.createCell(15).setCellValue(getRandomSeriaDoc());
        row.createCell(16).setCellValue("Паспорт гражданина РФ");
        row.createCell(17).setCellValue(seriaDoc);
        row.createCell(18).setCellValue(passportNumber);
        row.createCell(19).setCellValue(getRandomDepartmentCode());
        row.createCell(20).setCellValue("01.06.2024");
        row.createCell(21).setCellValue("Отделом УФМС");
        row.createCell(22).setCellValue("01.06.1996");
        row.createCell(23).setCellValue("Ряжск");
        row.createCell(24).setCellValue("Россия");
        row.createCell(25).setCellValue("84955555556");
        row.createCell(26).setCellValue("84955555557");
        row.createCell(27).setCellValue("(7903)555-75-54");
        row.createCell(28).setCellValue("qwerty@mail.ru");
        row.createCell(29).setCellValue("Ряжский");
        row.createCell(30).setCellValue(usingRandomLatinStringMinusDate());
        row.createCell(31).setCellValue(usingRandomLatinStringMinusDate());
        row.createCell(32).setCellValue(generateInn());
        row.createCell(33).setCellValue(generateSnils());
        row.createCell(34).setCellValue(14);
        row.createCell(35).setCellValue(seriaDoc);
        row.createCell(36).setCellValue(passportNumber);
        row.createCell(37).setCellValue("Отделом УФМС");
        row.createCell(38).setCellValue("01.06.2024");
        row.createCell(39).setCellValue("01.06.2034");
        row.createCell(40).setCellValue(i);
        row.createCell(41).setCellValue(i*2);
        row.createCell(42).setCellValue(getRandomPassportNumber());
        row.createCell(43).setCellValue("029/2050");


      }

      FileOutputStream fileOut = new FileOutputStream(filename);
      workbook.write(fileOut);
      fileOut.close();
    }
  }
}
