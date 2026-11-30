package forwork;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Date;

public class SecToDateTime {
    public static void main(String[] args) {
long milliSec = 1660832713601L;
        Date date = new Date(milliSec);
        DateConvertionFacade dateConvertionFacade = new DateConvertionFacade();
        LocalDateTime localDateTime = dateConvertionFacade.convertToLocalDateTimeViaInstant(date);
System.out.print(localDateTime);

    }
}
class DateConvertionFacade {
    public LocalDate convertToLocalDateViaInstant(Date dateToConvert) {
        return dateToConvert.toInstant()
                .atZone(ZoneId.systemDefault())
                .toLocalDate();
    }
    public LocalDateTime convertToLocalDateTimeViaInstant(Date dateToConvert) {
        return dateToConvert.toInstant()
                .atZone(ZoneId.systemDefault())
                .toLocalDateTime();
    }
}
