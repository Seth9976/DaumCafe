package b;

import U7.l;
import kotlin.L;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;

public final class t extends Lambda implements l {
    public static final t a;

    static {
        t.a = new t();
    }

    public t() {
        super(1);
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        A.checkNotNullParameter(((O.l)object0), "it");
        return L.INSTANCE;
    }
}

