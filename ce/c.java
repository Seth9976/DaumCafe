package ce;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Locale;

public final class c extends ThreadLocal {
    @Override
    public Object initialValue() {
        Object object0 = new SimpleDateFormat("EEE, dd MMM yyyy HH:mm:ss \'GMT\'", Locale.US);
        ((DateFormat)object0).setLenient(false);
        ((DateFormat)object0).setTimeZone(Zd.c.UTC);
        return object0;
    }
}

