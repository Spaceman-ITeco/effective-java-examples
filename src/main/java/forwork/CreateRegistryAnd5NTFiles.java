package forwork;

import org.apache.poi.hssf.usermodel.HSSFRow;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.CellType;

import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.nio.charset.Charset;
import java.text.SimpleDateFormat;
import java.util.*;

import static forwork.CreateRegistryExcel.*;
import static forwork.CreateTXTFile.*;

public class CreateRegistryAnd5NTFiles {
    public static void main(String[] args){
        try(
                FileWriter writer =
                        new FileWriter("src/main/java/forwork/files/Kfile.txt", Charset.forName( "windows-1251" ));
                FileWriter rFile =
                        new FileWriter("src/main/java/forwork/files/Rfile.txt", Charset.forName( "windows-1251" ));
                FileWriter scFile =
                        new FileWriter("src/main/java/forwork/files/SCfile.txt", Charset.forName( "windows-1251" ) );
        )
        {
            String filename = "src/main/java/forwork/files/" + usingRandomLatinString() + ".xls";
            HSSFWorkbook workbook = new HSSFWorkbook();
            HSSFSheet sheet = workbook.createSheet("Ведомость");

            HSSFRow rowhide = sheet.createRow((short) 0);
            rowhide.createCell(0).setCellType(CellType.STRING);
            rowhide.setZeroHeight(true);

            HSSFRow rowhead = sheet.createRow((short) 1);
            rowhead.createCell(0).setCellType(CellType.STRING);
            rowhead.createCell(1).setCellValue("№ п/п");
            rowhead.createCell(2).setCellValue("Код организации");
            rowhead.createCell(3).setCellValue("Табельный номер");
            rowhead.createCell(4).setCellValue("Фамилия");
            rowhead.createCell(5).setCellValue("Имя");
            rowhead.createCell(6).setCellValue("Отчество");
            rowhead.createCell(7).setCellValue("Пол");
            rowhead.createCell(8).setCellValue("Страна");
            rowhead.createCell(9).setCellValue("Индекс");
            rowhead.createCell(10).setCellValue("Регион");
            rowhead.createCell(11).setCellValue("Район");
            rowhead.createCell(12).setCellValue("Город");
            rowhead.createCell(13).setCellValue("Населенный пункт");
            rowhead.createCell(14).setCellValue("Улица");
            rowhead.createCell(15).setCellValue("Дом");
            rowhead.createCell(16).setCellValue("Корпус");
            rowhead.createCell(17).setCellValue("Квартира");
            rowhead.createCell(18).setCellValue("Тип паспорта");
            rowhead.createCell(19).setCellValue("Серия паспорта");
            rowhead.createCell(20).setCellValue("Номер паспорта");
            rowhead.createCell(21).setCellValue("Код подразделения");
            rowhead.createCell(22).setCellValue("Когда выдан");
            rowhead.createCell(23).setCellValue("Кем выдан");
            rowhead.createCell(24).setCellValue("Дата рождения");
            rowhead.createCell(25).setCellValue("Место рождения");
            rowhead.createCell(26).setCellValue("Гражданство");
            rowhead.createCell(27).setCellValue("Телефон домашний");
            rowhead.createCell(28).setCellValue("Телефон служебный");
            rowhead.createCell(29).setCellValue("Телефон мобильный");
            rowhead.createCell(30).setCellValue("Адрес электронной почты");
            rowhead.createCell(31).setCellValue("Контрольная информация");
            rowhead.createCell(32).setCellValue("Имя в латинской транскрипции");
            rowhead.createCell(33).setCellValue("Фамилия в латинской транскрипции");
            rowhead.createCell(34).setCellValue("ИНН");
            rowhead.createCell(35).setCellValue("СНИЛС");

            // запись всей строки
            String e = "!";
            SimpleDateFormat sdfDate = new SimpleDateFormat("dd.MM.yyyy");//dd/MM/yyyy
            Date now = new Date();
            Calendar cal = GregorianCalendar.getInstance();
            cal.setTime(now);
            String strDate = sdfDate.format(cal.getTime());
            int obpo = 2345678;

            for (int i = 1; i<9; i++)
            {
                String lastName=usingRandomString();
                String firstName=usingRandomString();
                String middleName=usingRandomString();
                String seriaDoc =getRandomSeriaDoc();
                String passportNumber =getRandomPassportNumber();
                String number5NT = 1+getRandomSeriaDoc()+getRandomPassportNumber();
                String accountNumber = getRandomAccountNumber();
                String text = i+e+lastName+e+firstName+e+middleName+e+21+e+seriaDoc+e+passportNumber
                        +e+"Открыта"+e+"01.07.2027"+e+"Зарп MC World Пак Зарп Универсал СИБУР"
                        +e+number5NT+e+accountNumber+e+ "01.07.2028"+e+e+e+e;
                String rText = i+e+obpo+e+21+e+seriaDoc+e+passportNumber+e+lastName+e+firstName+e+
                        middleName+e+number5NT+e+accountNumber+e+strDate;
                String scText = i+e+"028"+e+obpo+e+lastName+e+firstName+e+middleName+e+21+e+seriaDoc+e+
                        passportNumber +e+accountNumber+e+number5NT+e+"Выдана"+e+"30.06.2033";

                HSSFRow row = sheet.createRow((short) i+1);

                row.createCell(0).setCellValue("");
                row.createCell(1).setCellValue(i);
                row.createCell(2).setCellValue(getRandomSeriaDoc());
                row.createCell(3).setCellValue(getRandomPassportNumber());
                row.createCell(4).setCellValue(lastName);
                row.createCell(5).setCellValue(firstName);
                row.createCell(6).setCellValue(middleName);
                row.createCell(7).setCellValue(getSex());
                row.createCell(8).setCellValue("Россия");
                row.createCell(9).setCellValue(getRandomPassportNumber());
                row.createCell(10).setCellValue("Рязанская область");
                row.createCell(11).setCellValue("Ряжский");
                row.createCell(12).setCellValue("Ряжск");
                row.createCell(13).setCellValue("Ряжск");
                row.createCell(14).setCellValue("Владимировка");
                row.createCell(15).setCellValue(getRandomSeriaDoc());
                row.createCell(16).setCellValue(getRandomSeriaDoc());
                row.createCell(17).setCellValue(getRandomSeriaDoc());
                row.createCell(18).setCellValue("Паспорт гражданина РФ");
                row.createCell(19).setCellValue(seriaDoc);
                row.createCell(20).setCellValue(passportNumber);
                row.createCell(21).setCellValue(getRandomDepartmentCode());
                row.createCell(22).setCellValue("01.06.2024");
                row.createCell(23).setCellValue("Отделом УФМС");
                row.createCell(24).setCellValue("01.06.1996");
                row.createCell(25).setCellValue("Ряжск");
                row.createCell(26).setCellValue("Россия");
                row.createCell(27).setCellValue("84955555556");
                row.createCell(28).setCellValue("84955555557");
                row.createCell(29).setCellValue("(7903)555-75-54");
                row.createCell(30).setCellValue("qwerty@mail.ru");
                row.createCell(31).setCellValue("Ряжский");
                row.createCell(32).setCellValue(usingRandomLatinStringMinusDate());
                row.createCell(33).setCellValue(usingRandomLatinStringMinusDate());
                row.createCell(34).setCellValue(generateInn());
                row.createCell(35).setCellValue(generateSnils());


                writer.write(text);
                rFile.write(rText);
                scFile.write(scText);
                // запись по символам
                writer.append('\n');
                rFile.append('\n');
                scFile.append('\n');
            }
            writer.append("Обработан");
            writer.flush();
            rFile.flush();
            scFile.flush();
            PrintWriter out = new PrintWriter(scFile, Boolean.parseBoolean("Cp1251"));
            out.flush();
            FileOutputStream fileOut = new FileOutputStream(filename);
            workbook.write(fileOut);
            fileOut.close();
        }
        catch(IOException ex){

            System.out.println(ex.getMessage());
        }

    }
}
