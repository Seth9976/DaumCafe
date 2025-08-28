package androidx.core.util;

import kotlin.jvm.internal.A;

public final class k extends j {
    public final Object c;

    public k(int v) {
        super(v);
        this.c = new Object();
    }

    @Override  // androidx.core.util.j
    public Object acquire() {
        Object object1;
        Object object0 = this.c;
        __monitor_enter(object0);
        try {
            object1 = super.acquire();
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
        return object1;
    }

    @Override  // androidx.core.util.j
    public boolean release(Object object0) {
        boolean z;
        A.checkNotNullParameter(object0, "instance");
        Object object1 = this.c;
        __monitor_enter(object1);
        try {
            z = super.release(object0);
        }
        catch(Throwable throwable0) {
            __monitor_exit(object1);
            throw throwable0;
        }
        __monitor_exit(object1);
        return z;
    }
}

