package forwork;

import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;

public class DateInFuture {
    public static void main(String[] args) {
        SimpleDateFormat sdfDate = new SimpleDateFormat("yyyy-MM-dd");//dd/MM/yyyy
        Date now = new Date();
        Calendar cal = GregorianCalendar.getInstance();
        cal.setTime(now);
        cal.add(GregorianCalendar.YEAR,3);
        sdfDate.format(cal.getTime());
        String strDate = sdfDate.format(cal.getTime());
        System.out.println(strDate);
    }


}
