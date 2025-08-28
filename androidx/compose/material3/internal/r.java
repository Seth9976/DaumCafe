package androidx.compose.material3.internal;

import android.text.format.DateFormat;
import java.util.Locale;
import java.util.Map;

public abstract class r {
    public static final n createCalendarModel(Locale locale0) {
        return new p(locale0);
    }

    public static final String formatWithSkeleton(long v, String s, Locale locale0, Map map0) {
        String s1 = "S:" + s + locale0.toLanguageTag();
        Object object0 = map0.get(s1);
        if(object0 == null) {
            object0 = DateFormat.getBestDateTimePattern(locale0, s);
            map0.put(s1, object0);
        }
        return p.Companion.formatWithPattern(v, object0.toString(), locale0, map0);
    }
}

