package androidx.compose.material3.internal;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

public abstract class n {
    public static final int $stable = 8;
    public final Locale a;
    public final LinkedHashMap b;

    public n(Locale locale0) {
        super();
        this.a = locale0;
        this.b = new LinkedHashMap();
    }

    public abstract String formatWithPattern(long arg1, String arg2, Locale arg3);

    public final String formatWithSkeleton(m m0, String s, Locale locale0) {
        return r.formatWithSkeleton(m0.getUtcTimeMillis(), s, locale0, this.b);
    }

    public final String formatWithSkeleton(s s0, String s1, Locale locale0) {
        return r.formatWithSkeleton(s0.getStartUtcTimeMillis(), s1, locale0, this.b);
    }

    public static String formatWithSkeleton$default(n n0, m m0, String s, Locale locale0, int v, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: formatWithSkeleton");
        }
        if((v & 4) != 0) {
            locale0 = n0.a;
        }
        return n0.formatWithSkeleton(m0, s, locale0);
    }

    public static String formatWithSkeleton$default(n n0, s s0, String s1, Locale locale0, int v, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: formatWithSkeleton");
        }
        if((v & 4) != 0) {
            locale0 = n0.a;
        }
        return n0.formatWithSkeleton(s0, s1, locale0);
    }

    public abstract m getCanonicalDate(long arg1);

    public abstract t getDateInputFormat(Locale arg1);

    public static t getDateInputFormat$default(n n0, Locale locale0, int v, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getDateInputFormat");
        }
        if((v & 1) != 0) {
            locale0 = n0.a;
        }
        return n0.getDateInputFormat(locale0);
    }

    public abstract int getDayOfWeek(m arg1);

    public abstract int getFirstDayOfWeek();

    public final Map getFormatterCache$material3_release() {
        return this.b;
    }

    public final Locale getLocale() {
        return this.a;
    }

    public abstract s getMonth(int arg1, int arg2);

    public abstract s getMonth(long arg1);

    public abstract s getMonth(m arg1);

    public abstract m getToday();

    public abstract List getWeekdayNames();

    public abstract s minusMonths(s arg1, int arg2);

    public abstract m parse(String arg1, String arg2);

    public abstract s plusMonths(s arg1, int arg2);
}

