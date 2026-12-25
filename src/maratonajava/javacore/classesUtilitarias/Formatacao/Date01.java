package maratonajava.javacore.classesUtilitarias.Formatacao;

import java.text.DateFormat;
import java.util.Calendar;

public class Date01 {
    public static void main(String[] args) {
        Calendar c = Calendar.getInstance();
        DateFormat[] df = new DateFormat[7];
        System.out.println(c.getCalendarType());
        df[0] = DateFormat.getDateInstance();
        df[1] = DateFormat.getTimeInstance();
        df[2] = DateFormat.getDateTimeInstance();
        df[3] = DateFormat.getDateInstance(DateFormat.SHORT);
        df[4] = DateFormat.getDateInstance(DateFormat.MEDIUM);
        df[5] = DateFormat.getDateInstance(DateFormat.LONG);
        df[6] = DateFormat.getDateInstance(DateFormat.FULL);

        for (DateFormat data : df) {
            System.out.println(data.format(c.getTime()));
        }
    }
}
