package ce;

import java.text.DateFormat;
import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import kotlin.jvm.internal.A;

public abstract class d {
    public static final long MAX_DATE = 0xE677D21FDBFFL;
    public static final c a;
    public static final String[] b;
    public static final DateFormat[] c;

    static {
        d.a = new c();  // 初始化器: Ljava/lang/ThreadLocal;-><init>()V
        d.b = new String[]{"EEE, dd MMM yyyy HH:mm:ss zzz", "EEEE, dd-MMM-yy HH:mm:ss zzz", "EEE MMM d HH:mm:ss yyyy", "EEE, dd-MMM-yyyy HH:mm:ss z", "EEE, dd-MMM-yyyy HH-mm-ss z", "EEE, dd MMM yy HH:mm:ss z", "EEE dd-MMM-yyyy HH:mm:ss z", "EEE dd MMM yyyy HH:mm:ss z", "EEE dd-MMM-yyyy HH-mm-ss z", "EEE dd-MMM-yy HH:mm:ss z", "EEE dd MMM yy HH:mm:ss z", "EEE,dd-MMM-yy HH:mm:ss z", "EEE,dd-MMM-yyyy HH:mm:ss z", "EEE, dd-MM-yyyy HH:mm:ss z", "EEE MMM d yyyy HH:mm:ss z"};
        d.c = new DateFormat[15];
    }

    public static final Date toHttpDateOrNull(String s) {
        Date date1;
        int v;
        A.checkNotNullParameter(s, "<this>");
        if(s.length() == 0) {
            return null;
        }
        ParsePosition parsePosition0 = new ParsePosition(0);
        Date date0 = ((DateFormat)d.a.get()).parse(s, parsePosition0);
        if(parsePosition0.getIndex() == s.length()) {
            return date0;
        }
        String[] arr_s = d.b;
        __monitor_enter(arr_s);
        try {
            v = 0;
            while(true) {
                if(v >= arr_s.length) {
                    goto label_28;
                }
                DateFormat[] arr_dateFormat = d.c;
                DateFormat dateFormat0 = arr_dateFormat[v];
                if(dateFormat0 == null) {
                    dateFormat0 = new SimpleDateFormat(d.b[v], Locale.US);
                    dateFormat0.setTimeZone(Zd.c.UTC);
                    arr_dateFormat[v] = dateFormat0;
                }
                parsePosition0.setIndex(0);
                date1 = dateFormat0.parse(s, parsePosition0);
                if(parsePosition0.getIndex() != 0) {
                    goto label_24;
                }
                ++v;
            }
        }
        catch(Throwable throwable0) {
        }
        __monitor_exit(arr_s);
        throw throwable0;
    label_24:
        __monitor_exit(arr_s);
        return date1;
    label_28:
        __monitor_exit(arr_s);
        return null;
    }

    public static final String toHttpDateString(Date date0) {
        A.checkNotNullParameter(date0, "<this>");
        String s = ((DateFormat)d.a.get()).format(date0);
        A.checkNotNullExpressionValue(s, "STANDARD_DATE_FORMAT.get().format(this)");
        return s;
    }
}

