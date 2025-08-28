package androidx.core.os;

import android.content.res.Configuration;

public abstract class j {
    public static p getLocales(Configuration configuration0) {
        return p.wrap(i.a(configuration0));
    }

    public static void setLocales(Configuration configuration0, p p0) {
        i.b(configuration0, p0);
    }
}

