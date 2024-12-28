package top.qiguaideaaaa.log.prefix;

import java.text.SimpleDateFormat;
import java.util.Date;

public class TimeLogPrefix extends LogPrefix {
    public static String timePattern = "HH:mm:ss";
    private final Date time;
    public TimeLogPrefix(Date date) {
        super(formatTime(date), PrefixType.TIME);
        this.time = date;
    }

    public static void setPattern(String newPattern){
        if(newPattern == null) return;
        timePattern = newPattern;
    }

    private static String formatTime(Date date){
        SimpleDateFormat formatter = new SimpleDateFormat(timePattern);
        return formatter.format(date);
    }

    @Override
    public Date getData() {
        return time;
    }
}
