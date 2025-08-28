package androidx.core.os;

import android.os.LocaleList;
import java.util.Locale;

public abstract class o {
    public static LocaleList a(Locale[] arr_locale) {
        return new LocaleList(arr_locale);
    }

    public static LocaleList b() {
        return LocaleList.getAdjustedDefault();
    }

    public static LocaleList c() {
        return LocaleList.getDefault();
    }
}

