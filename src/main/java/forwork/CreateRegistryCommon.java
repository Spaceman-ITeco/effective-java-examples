package forwork;

import org.apache.poi.hssf.usermodel.HSSFRow;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;

import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.nio.charset.Charset;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Random;

import static forwork.CreateRegistryExcel.*;
import static forwork.CreateRegistryExcel.generateSnils;
import static forwork.CreateTXTFile.getRandomAccountNumber;

public class CreateRegistryCommon {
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

            HSSFRow rowhead = sheet.createRow((short) 0);
            rowhead.createCell(0).setCellValue("№ п/п");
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

            // запись всей строки
            String e = "!";
            SimpleDateFormat sdfDate = new SimpleDateFormat("dd.MM.yyyy");//dd/MM/yyyy
            Date now = new Date();
            Calendar cal = GregorianCalendar.getInstance();
            cal.setTime(now);
            String strDate = sdfDate.format(cal.getTime());
            long obpo = 2400011396L;//43211;//23221;2345678;//12236;//

            for (int i = 1; i<3; i++)
            {
                String lastName=usingRandomString();
                String firstName=usingRandomString();
                String middleName=usingRandomString();
                String seriaDoc =getRandomSeriaDoc();
                String passportNumber =getRandomPassportNumber();
                String number5NT = 1+getRandomSeriaDoc()+getRandomPassportNumber();
                String accountNumber = getRandomAccountNumber();
                String text = i+e+lastName+e+firstName+e+middleName+e+21+e+seriaDoc+e+passportNumber
                        +e+"Открыта"+e+"23.10.2027"+e+"Зарп МИР Advanced Instant Пакет Зарп Мир"
                        +e+number5NT+e+accountNumber+e+ "07.12.2025"+e+e+e+e;
                String rText = i+e+obpo+e+21+e+seriaDoc+e+passportNumber+e+lastName+e+firstName+e+
                        middleName+e+number5NT+e+accountNumber+e+strDate;
                String scText = i+e+"001"+e+obpo+e+lastName+e+firstName+e+middleName+e+21+e+seriaDoc+e+
                        passportNumber +e+accountNumber+e+number5NT+e+"Выдана"+e+"30.06.2033";

                HSSFRow row = sheet.createRow((short) i);

                row.createCell(0).setCellValue(i);
                row.createCell(1).setCellValue(getRandomSeriaDoc());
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
                row.createCell(25).setCellValue(generatePhones());
                row.createCell(26).setCellValue(generatePhones());
                row.createCell(27).setCellValue(generatePhones());
                row.createCell(28).setCellValue(generateEmail());
                row.createCell(29).setCellValue("Ряжский");
                row.createCell(30).setCellValue(usingRandomLatinStringMinusDate());
                row.createCell(31).setCellValue(usingRandomLatinStringMinusDate());
                row.createCell(32).setCellValue(generateInn());
                row.createCell(33).setCellValue(generateSnils());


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
    public static String generateEmail()
    { String randomEmail = usingRandomLatinString() + "@"+usingLatinAndDigitals()+".ru";
        return randomEmail;}

    public static String usingRandomLatinString()  {
        Random random = new Random();
        String alphabetsInLowerCase = "abcdefghijklmnopqrstuvwxyz";
        SimpleDateFormat sdfDate = new SimpleDateFormat("yyyy-MM-dd");//dd/MM/yyyy
        Date now = new Date();
        Calendar cal = GregorianCalendar.getInstance();
        cal.setTime(now);
        sdfDate.format(cal.getTime());
        String strDate = sdfDate.format(cal.getTime());
        // initialize a string to hold result
        StringBuffer randomString = new StringBuffer();
        // loop for i times
        for (int i = 0; i < 6; i++) {
            // generate a random number between 0 and length of all characters
            int randomIndex = random.nextInt(alphabetsInLowerCase.length());
            // retrieve character at index and add it to result
            randomString.append(alphabetsInLowerCase.charAt(randomIndex));
        }
        return randomString + strDate;
    }

    public static String usingLatinAndDigitals()
    {
        Random random = new Random();
        String alphabetsInLowerCase = "abcdefghijklmnopqrstuvwxyz";
        int d = (int) (Math.random() * 10);
        StringBuilder randomString = new StringBuilder();
        // loop for i times
        for (int i = 0; i < 6; i++) {
            // generate a random number between 0 and length of all characters
            int randomIndex = random.nextInt(alphabetsInLowerCase.length());
            // retrieve character at index and add it to result
            randomString.append(alphabetsInLowerCase.charAt(randomIndex));
        }

        return randomString.toString() +d;
    }
    public static String generatePhones()
    {Random rand = new Random();
        int three = rand.nextInt(899) + 100;
        int two = rand.nextInt(99) + 10;
        int two2 = rand.nextInt(99) + 10;
        if(two>=100)
            two = two/10 + rand.nextInt(9) + 1;
        if(two2>=100)
            two2 = two2/10 + rand.nextInt(9) + 1;
        String phone = "+7(" + three +")"+three+"-"+two+"-"+two2;
    return phone;}
}
