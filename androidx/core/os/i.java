package androidx.core.os;

import android.content.res.Configuration;
import android.os.LocaleList;

public abstract class i {
    public static LocaleList a(Configuration configuration0) {
        return configuration0.getLocales();
    }

    public static void b(Configuration configuration0, p p0) {
        configuration0.setLocales(((LocaleList)p0.unwrap()));
    }
}

