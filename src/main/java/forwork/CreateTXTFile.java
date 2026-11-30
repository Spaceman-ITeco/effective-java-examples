package forwork;

import java.io.FileWriter;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.*;

import static forwork.CreateRegistryExcel.*;

public class CreateTXTFile {
    public static void main(String[] args){
        try(
                FileWriter writer =
                        new FileWriter("src/main/java/forwork/files/Kfile.txt", false);
                FileWriter rFile =
                        new FileWriter("src/main/java/forwork/files/Rfile.txt", false);
                FileWriter scFile =
                        new FileWriter("src/main/java/forwork/files/SCfile.txt", false);
                )
        {
            // запись всей строки
            String e = "!";
            SimpleDateFormat sdfDate = new SimpleDateFormat("dd.MM.yyyy");//dd/MM/yyyy
            Date now = new Date();
            Calendar cal = GregorianCalendar.getInstance();
            cal.setTime(now);
            String strDate = sdfDate.format(cal.getTime());
            int obpo = 23221;

            for (int i = 1; i<100; i++)
            {
                String lastName=usingRandomString();
                String firstName=usingRandomString();
                String middleName=usingRandomString();
                String seriaDoc =getRandomSeriaDoc();
                String passportNumber =getRandomPassportNumber();
                String number5NT = 1+getRandomSeriaDoc()+getRandomPassportNumber();
                String accountNumber = getRandomAccountNumber();
                String text = i+e+lastName+e+firstName+e+middleName+e+21+e+seriaDoc+e+passportNumber
                    +e+"Открыта"+e+"28.06.2027"+e+"Autotest Salary Card Product"
                    +e+number5NT+e+accountNumber+e+ "01.01.2050"+e+e+e+e;
                String rText = i+e+obpo+e+21+e+seriaDoc+e+passportNumber+e+lastName+e+firstName+e+
                        middleName+e+number5NT+e+accountNumber+e+strDate;
                String scText = i+e+"028"+e+obpo+e+lastName+e+firstName+e+middleName+e+21+e+seriaDoc+e+
                        passportNumber +e+accountNumber+e+number5NT+e+"Карта доставлена в офис"+e+"30.06.2033";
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
        }
        catch(IOException ex){

            System.out.println(ex.getMessage());
        }
    }

    public static String getRandomAccountNumber() {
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

    public static String getRandomNotResidentAccountNumber() {
        Random rand = new Random();
        String accountNumber = "40817810099910004312";
        String bic = "044525823"; // Ф-Л БАНКА ГПБ (АО) "ЮЖНЫЙ" — Краснодар, Краснодарский край
        int currency = 810; // рубли
        int firstGroup = 40820; // нерезиденты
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
}


