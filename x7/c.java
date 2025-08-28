package X7;

import U7.q;
import kotlin.jvm.internal.A;

public final class c {
    public static final c INSTANCE;

    static {
        c.INSTANCE = new c();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public final g notNull() {
        return new d();
    }

    public final g observable(Object object0, q q0) {
        A.checkNotNullParameter(q0, "onChange");
        return new a(object0, q0);
    }

    public final g vetoable(Object object0, q q0) {
        A.checkNotNullParameter(q0, "onChange");
        return new b(object0, q0);
    }
}

