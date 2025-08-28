package b;

import U7.l;
import java.util.List;
import kotlin.L;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;

public final class w extends Lambda implements l {
    public static final w a;

    static {
        w.a = new w();
    }

    public w() {
        super(1);
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        A.checkNotNullParameter(((List)object0), "it");
        return L.INSTANCE;
    }
}

