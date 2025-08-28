package net.daum.android.cafe.util;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public final class w0 {
    public final SimpleDateFormat a;

    public w0(String s) {
        super();
        SimpleDateFormat simpleDateFormat0 = new SimpleDateFormat(s);
        this.a = simpleDateFormat0;
        simpleDateFormat0.setTimeZone(K.a);
    }

    public w0(String s, Locale locale0) {
        super();
        SimpleDateFormat simpleDateFormat0 = new SimpleDateFormat(s, locale0);
        this.a = simpleDateFormat0;
        simpleDateFormat0.setTimeZone(K.a);
    }

    public String formatKST(Date date0) {
        String s;
        __monitor_enter(this);
        try {
            s = this.a.format(date0);
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
        return s;
    }

    public Date parseKST(String s) {
        Date date0;
        __monitor_enter(this);
        try {
            date0 = this.a.parse(s);
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
        return date0;
    }
}

