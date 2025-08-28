package H5;

import A5.c;
import U7.l;
import kotlin.jvm.internal.A;

public abstract class i {
    public static final h getCrashlytics(c c0) {
        A.checkNotNullParameter(c0, "<this>");
        h h0 = h.getInstance();
        A.checkNotNullExpressionValue(h0, "getInstance()");
        return h0;
    }

    public static final void setCustomKeys(h h0, l l0) {
        A.checkNotNullParameter(h0, "<this>");
        A.checkNotNullParameter(l0, "init");
        l0.invoke(new k(h0));
    }
}

