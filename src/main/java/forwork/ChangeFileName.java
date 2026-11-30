package forwork;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Random;


public class ChangeFileName {

    private static void copyFile(File src, File dest) throws IOException {
        Files.copy(src.toPath(), dest.toPath(), StandardCopyOption.REPLACE_EXISTING);
    }
    public static void main(String[] args) {

            // original file
            File file = new File( "src/main/java/forwork/employee_import_10062024.xls");
            //new file
            String newFile="src/main/java/forwork/" + usingRandomLatinString() + ".xls";
            File dest = new File(newFile);
        try {
            copyFile(file, dest);
            System.out.println("File copied successfully.");
        }
        catch (IOException ex) {
            ex.printStackTrace();
        }
         dest.delete();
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
