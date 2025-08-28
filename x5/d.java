package X5;

import V5.g;
import V5.h;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;

public final class d implements g {
    public static final SimpleDateFormat a;

    static {
        SimpleDateFormat simpleDateFormat0 = new SimpleDateFormat("yyyy-MM-dd\'T\'HH:mm:ss.SSS\'Z\'", Locale.US);
        d.a = simpleDateFormat0;
        simpleDateFormat0.setTimeZone(TimeZone.getTimeZone("UTC"));
    }

    @Override  // V5.g
    public void encode(Object object0, Object object1) {
        this.encode(((Date)object0), ((h)object1));
    }

    public void encode(Date date0, h h0) {
        h0.add(d.a.format(date0));
    }
}

