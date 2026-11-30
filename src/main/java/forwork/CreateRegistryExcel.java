package forwork;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import org.apache.poi.hssf.usermodel.HSSFRow;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.CellType;

import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.*;

import static java.util.stream.Collectors.joining;

public class CreateRegistryExcel {
    public static void main(String[] args){
        try {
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

            int i = 0;

            for (i =2; i<200; i++)
            {HSSFRow row = sheet.createRow((short) i);

            row.createCell(0).setCellValue("");
            row.createCell(1).setCellValue(i-1);
            row.createCell(2).setCellValue(getRandomSeriaDoc());
            row.createCell(3).setCellValue(getRandomPassportNumber());
            row.createCell(4).setCellValue(usingRandomString());
            row.createCell(5).setCellValue(usingRandomString());
            row.createCell(6).setCellValue(usingRandomString());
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
            row.createCell(19).setCellValue(getRandomSeriaDoc());
            row.createCell(20).setCellValue(getRandomPassportNumber());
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
            row.createCell(35).setCellValue(generateSnils()); }

            FileOutputStream fileOut = new FileOutputStream(filename);
            workbook.write(fileOut);
        //    AkitaScenario.getInstance().setVar("fileBody", fileBody = filename);
            fileOut.close();
            System.out.println("Your excel file has been generated!");
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }



    }
    static void updateField(ObjectNode node, String fieldName, String newValue) {
        if (node.has(fieldName)) // проверить наличие поля в текущем объекте
            node.put(fieldName, newValue);

        // проверить вложенные поля
        for (Iterator<Map.Entry<String, JsonNode>> it = node.fields(); it.hasNext(); ) {
            Map.Entry<String, JsonNode> nested = it.next();
            if (nested.getValue().isObject()) {
                updateField((ObjectNode) nested.getValue(), fieldName, newValue);
            }
        }
    }

    public static String generateInn() {
        LinkedList<Integer> nums = new LinkedList<>();
        for (int i = 0; i < 10; i++) {
            nums.add(randomNumbers()[i]);
        }
        int n2 = getInnControlSum(nums, "n2_12");
        nums.add(n2);
        int n1 = getInnControlSum(nums, "n1_12");
        nums.add(n1);
        return nums.stream()
                .map(Object::toString)
                .collect(joining(""));
    }

    public static String generateSnils()
    {
        Random rand = new Random();
        int minSNILS = 100000000;
        int maxSNILS = 999999999;
        long SNILS = rand.nextInt((maxSNILS - minSNILS)) + minSNILS;
        String snils9 = String.valueOf(SNILS);
        int[] snilsArray = Arrays.stream(snils9.split("")).mapToInt(Integer::parseInt).toArray();
        int sum = 0;
        for (int i =0; i<snilsArray.length;i++)
        { sum = sum + snilsArray[i]*(9-i);}
        if(sum==100) {
            sum = 0;
        }
        else if (sum >= 101) {
            sum = sum % 101;
        }
        String snils2 = String.valueOf(sum);
        if (snils2.length()==1)
        {snils2 = "0"+snils2;}

        String fullSnils = snils9 + snils2;
        if(fullSnils.length()==12)
            fullSnils="";
        return fullSnils;
    }
    public static Integer[] randomNumbers() {
        StringBuilder innGen = new StringBuilder();
        int region = (int) (10 + Math.random() * 75); // Регион регистрации
        int inspection = (int) (10 + Math.random() * 89); //Код налоговой инспекции
        int number = (int) (111111 + Math.random() * 777777); //Номер записи регистрации
        for (var i : new int[]{region, inspection, number}) {
            String s = String.valueOf(i);
            innGen.append(s);
        }
        Integer[] innGenToMassive = new Integer[innGen.length()];
        for (int j = 0; j < innGen.length(); j++) {
            innGenToMassive[j] = innGen.charAt(j) - '0';
        }
        return innGenToMassive;
    }

    public static Integer getInnControlSum(List<Integer> nums, String type) {
        Map<String, List<Integer>> innControlType = Map.of(
                "n2_12", List.of(7, 2, 4, 10, 3, 5, 9, 4, 6, 8),
                "n1_12", List.of(3, 7, 2, 4, 10, 3, 5, 9, 4, 6, 8)
        );
        int n = 0;
        List<Integer> l = innControlType.get(type);
        for (int i = 0; i < l.size(); i++) {
            n += nums.get(i) * l.get(i);
        }
        return n % 11 % 10;
    }

    static String usingRandomString() {
        Random random = new Random();
        String alphabetsInLowerCase = "абвгдеёжзийклмнопрстуфхцчшщъыьэюя";

        // initialize a string to hold result
        StringBuffer randomString = new StringBuffer();
        // loop for 10 times
        for (int i = 0; i < 4; i++) {
            // generate a random number between 0 and length of all characters
            int randomIndex = random.nextInt(alphabetsInLowerCase.length());
            // retrieve character at index and add it to result
            randomString.append(alphabetsInLowerCase.charAt(randomIndex));
            if (i>1 && randomString.charAt(randomString.length() - 1)
                    ==randomString.charAt(randomString.length() - 2))
            {randomString.deleteCharAt(randomString.length() - 1);}
        }
        return "Авт-" + randomString.toString();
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
    public String getRandomUUID() {
        return String.valueOf(UUID.randomUUID());
    }

    public static String getRandomPassportNumber() {
        int min = 100000;
        int max = 999999;
        Random rand = new Random();
        int numberDoc = rand.nextInt((max - min) + 1) + min;
        return String.valueOf(numberDoc);
    }

    public static String getRandomSeriaDoc() {
        String seriaDoc = "0000";
        Random rand = new Random();
        int max = 99;
        int min = 10;
        int firstPart = rand.nextInt((max - min) + 1) + min;
        int maxYear = 26;
        int minYear = 0;
        int secondPart = rand.nextInt((maxYear - minYear) + 1) + minYear;
        String secondPartString = String.valueOf(secondPart);
        if (secondPartString.length() == 1) secondPartString = "0" + secondPartString;
        int maxYearOld = 99;
        int minYearOld = 97;
        int secondPartOld = rand.nextInt((maxYearOld - minYearOld) + 1) + minYearOld;
        int randomRand = rand.nextInt(9);
        if (randomRand > 1) seriaDoc = String.valueOf(firstPart) + secondPartString;
        else seriaDoc = String.valueOf(firstPart) + String.valueOf(secondPartOld);
        return seriaDoc;
    }

    public static String getRandomDepartmentCode() {
        String departmentCode = "000-000";
        Random rand = new Random();
        int max = 99;
        int min = 0;
        int maxEnd = 3;
        int firstPartBegin = rand.nextInt(max + 1);
        String firstPartBeginString = String.valueOf(firstPartBegin);
        if (firstPartBeginString.length() == 1) firstPartBeginString = "0" + firstPartBeginString;
        int firstPartEnd = rand.nextInt(maxEnd + 1);
        int secondPartBegin = rand.nextInt(max + 1);
        String secondPartBeginString = String.valueOf(secondPartBegin);
        if (secondPartBeginString.length() == 1) secondPartBeginString = "0" + secondPartBeginString;
        int secondPartEnd = rand.nextInt(maxEnd + 1);
        departmentCode =
                firstPartBeginString
                        + String.valueOf(firstPartEnd)
                        + "-"
                        + secondPartBeginString
                        + String.valueOf(secondPartEnd);
        return departmentCode;
    }

    public String getRandomAccountNumber() {
        Random rand = new Random();
        String accountNumber = "40817810099910004312";
        String bic = "044525823"; // Ф-Л БАНКА ГПБ (АО) "ЮЖНЫЙ" — Краснодар, Краснодарский край
        int currency = 810; // рубли
        int firstGroup = 40817; //
        int controlNumber = 0;
        int branchCode = 9991;
        int number = 0004312;
        String bicEnd = bic.substring(bic.length() - 3);
        int maxbranchCode = 9999;
        int minbranchCode = 1000;
        branchCode = rand.nextInt((maxbranchCode - minbranchCode) + 1) + minbranchCode;
        String branchCodeString = String.valueOf(branchCode);
        if (branchCodeString.length()==3)
            branchCodeString = "0"+branchCodeString;
        else if (branchCodeString.length()==2)
            branchCodeString = "00"+branchCodeString;
        int maxNumber = 9999999;
        int minNumber = 1000000;
        number = rand.nextInt((maxNumber - minNumber) + 1) + minNumber;
        String numberPartString = String.valueOf(number);
        while (numberPartString.length() < 7) {
            numberPartString = "0" + numberPartString;
        }
        String draftAccountNumber =
                bicEnd + firstGroup + currency + controlNumber + branchCodeString + numberPartString + "0";
        int[] arr = Arrays.stream(draftAccountNumber.split("")).mapToInt(Integer::parseInt).toArray();
        for (int i = 0; i < arr.length; i = i + 3) {
            arr[i] = arr[i] * 7;
            arr[i + 1] = arr[i + 1];
            arr[i + 2] = arr[i + 2] * 3;
        }
        int[] arr23 = new int[arr.length - 1];
        for (int i = 0; i < arr23.length; i++) {
            arr23[i] = arr[i];
        }

        int sum = 0;
        for (int j : arr23) {
            sum = sum + j;
        }
        String sumEnd = String.valueOf(sum).substring(String.valueOf(sum).length() - 1);

        Integer sumEnd3 = Integer.valueOf(sumEnd);
        String controlSurplus =
                String.valueOf(sumEnd3 * 3).substring(String.valueOf(sumEnd3 * 3).length() - 1);
        controlNumber = Integer.valueOf(controlSurplus);
        accountNumber =
                String.valueOf(firstGroup)
                        + String.valueOf(currency)
                        + String.valueOf(controlNumber)
                        + String.valueOf(branchCode)
                        + String.valueOf(number);
        return accountNumber;
    }

    public String getCurrentDate() {
        SimpleDateFormat sdfDate = new SimpleDateFormat("yyyy-MM-dd"); // dd/MM/yyyy
        Date now = new Date();
        String strDate = sdfDate.format(now);
        return strDate;
    }

    public String getPLusThreeYearsDate() {
        SimpleDateFormat sdfDate = new SimpleDateFormat("yyyy-MM-dd"); // dd/MM/yyyy
        Date now = new Date();
        Calendar cal = GregorianCalendar.getInstance();
        cal.setTime(now);
        cal.add(GregorianCalendar.YEAR, 3);
        sdfDate.format(cal.getTime());
        String strDate = sdfDate.format(cal.getTime());
        return strDate;
    }

    public String getMaskCardNumber() {
        Random rand = new Random();
        String maskCardNumber = "******";
        int maxFirstPart = 999999;
        int minFirstPart = 100000;
        int firstPart = rand.nextInt((maxFirstPart - minFirstPart) + 1) + minFirstPart;
        int maxSecondPart = 9999;
        int minSecondPart = 1000;
        int secondPart = rand.nextInt((maxSecondPart - minSecondPart) + 1) + minSecondPart;

        maskCardNumber = String.valueOf(firstPart) + maskCardNumber + String.valueOf(secondPart);
        return maskCardNumber;
    }

    static String usingRandomLatinStringMinusDate()  {
        Random random = new Random();
        String alphabetsInLowerCase = "abcdefghijklmnopqrstuvwxyz";
        // initialize a string to hold result
        StringBuffer randomString = new StringBuffer();
        // loop for i times
        for (int i = 0; i < 5; i++) {
            // generate a random number between 0 and length of all characters
            int randomIndex = random.nextInt(alphabetsInLowerCase.length());
            // retrieve character at index and add it to result
            randomString.append(alphabetsInLowerCase.charAt(randomIndex));
        }
        return "Auto" + randomString;
    }


    static String getSex()
    {String sex = "Ж";
        Random random = new Random();
        if(random.nextInt(2)==0)
            sex = "Ж";
        else sex = "М";
        return  sex;}
}
