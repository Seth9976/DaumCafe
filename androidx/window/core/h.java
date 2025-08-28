package androidx.window.core;

import U7.l;
import kotlin.jvm.internal.A;

public abstract class h {
    public static final g Companion;

    static {
        h.Companion = new g(null);
    }

    public h() {
        super();
    }

    public static String a(Object object0, String s) {
        A.checkNotNullParameter(object0, "value");
        A.checkNotNullParameter(s, "message");
        return s + " value: " + object0;
    }

    public abstract Object compute();

    public abstract h require(String arg1, l arg2);
}

