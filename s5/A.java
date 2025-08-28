package S5;

import H5.h;
import U7.l;
import kotlin.f;
import kotlin.jvm.internal.A;

public abstract class a {
    public static final h getCrashlytics(j6.a a0) {
        A.checkNotNullParameter(a0, "<this>");
        h h0 = h.getInstance();
        A.checkNotNullExpressionValue(h0, "getInstance()");
        return h0;
    }

    @f
    public static final void setCustomKeys(h h0, l l0) {
        A.checkNotNullParameter(h0, "<this>");
        A.checkNotNullParameter(l0, "init");
        l0.invoke(new c(h0));
    }
}

