package net.daum.android.cafe.v5.domain.base;

import Tb.a;
import Tb.e;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class c {
    public c(s s0) {
        super();
    }

    public final B createHttpError(String s, int v) {
        B b0;
        A.checkNotNullParameter(s, "errorBody");
        try {
            b0 = (B)e.getJSON_SPEC().decodeFromString(a.INSTANCE, s);
        }
        catch(Exception exception0) {
            bc.a.e(exception0);
            t t0 = new t(null, null, 3, null);
            t0.setThrowable(exception0);
            b0 = t0;
        }
        b0.setHttpErrorCode(v);
        return b0;
    }
}

