package forwork;

import org.apache.poi.hssf.usermodel.HSSFRow;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;

import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Random;

public class CreateExcelFile {
  public static void main(String[] args) {
    try {
      String filename = "src/main/java/forwork/files/" + usingRandomLatinString() + ".xls";
      HSSFWorkbook workbook = new HSSFWorkbook();
      HSSFSheet sheet = workbook.createSheet("Sheet1");

      HSSFRow rowhead = sheet.createRow((short) 0);
      rowhead.createCell(0).setCellValue("Номер п/п");
      rowhead.createCell(1).setCellValue("Код организации");
      rowhead.createCell(2).setCellValue("Тип паспорта");
      rowhead.createCell(3).setCellValue("Серия паспорта");
      rowhead.createCell(4).setCellValue("Номер паспорта");
      rowhead.createCell(5).setCellValue("Фамилия");
      rowhead.createCell(6).setCellValue("Имя");
      rowhead.createCell(7).setCellValue("Отчество");
      rowhead.createCell(8).setCellValue("Номер карточного счета Держателя");
      rowhead.createCell(9).setCellValue("БИК банка");

      HSSFRow row = sheet.createRow((short) 1);
      row.createCell(0).setCellValue("1");
      row.createCell(1).setCellValue("1234");
      row.createCell(2).setCellValue("21");
      row.createCell(3).setCellValue("4604");
      row.createCell(4).setCellValue("423544");
      row.createCell(5).setCellValue("Авто");
      row.createCell(6).setCellValue("Авто");
      row.createCell(7).setCellValue("Авто");
      row.createCell(8).setCellValue("044525823");
      row.createCell(9).setCellValue("40817810520204800107");

      FileOutputStream fileOut = new FileOutputStream(filename);
      workbook.write(fileOut);
      fileOut.close();
      System.out.println("Your excel file has been generated!");
    } catch (FileNotFoundException e) {
      throw new RuntimeException(e);
    } catch (IOException e) {
      throw new RuntimeException(e);
    }
  }
  static String usingRandomLatinString()  {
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
    return "Auto" + randomString + strDate;
  }
    }
