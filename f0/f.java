package F0;

import android.icu.util.ULocale;
import java.util.Locale;

public abstract class f {
    public static ULocale a(Object object0) {
        return ULocale.addLikelySubtags(((ULocale)object0));
    }

    public static ULocale b(Locale locale0) {
        return ULocale.forLocale(locale0);
    }

    public static String c(Object object0) {
        return ((ULocale)object0).getScript();
    }
}

