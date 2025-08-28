package Yb;

import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class h {
    public final String a;
    public final String b;
    public final Throwable c;

    public h(String s, String s1, Throwable throwable0) {
        A.checkNotNullParameter(s, "errorCode");
        super();
        this.a = s;
        this.b = s1;
        this.c = throwable0;
    }

    public h(String s, String s1, Throwable throwable0, int v, s s2) {
        if((v & 2) != 0) {
            s1 = null;
        }
        if((v & 4) != 0) {
            throwable0 = null;
        }
        this(s, s1, throwable0);
    }

    public final Throwable getCause() {
        return this.c;
    }

    public final String getErrorCode() {
        return this.a;
    }

    public final String getMessage() {
        return this.b;
    }
}

