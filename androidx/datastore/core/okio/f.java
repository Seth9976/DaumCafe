package androidx.datastore.core.okio;

import U7.a;
import kotlin.jvm.internal.A;

public final class f {
    public f() {
        super();
    }

    public final Object withLock(a a0) {
        Object object0;
        A.checkNotNullParameter(a0, "block");
        __monitor_enter(this);
        try {
            object0 = a0.invoke();
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
        return object0;
    }
}

