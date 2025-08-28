package kotlinx.coroutines;

import O7.a;
import kotlin.L;
import kotlin.coroutines.d;
import kotlinx.coroutines.internal.T;
import kotlinx.coroutines.internal.U;

public abstract class r1 {
    public static final q1 asContextElement(ThreadLocal threadLocal0, Object object0) {
        return new T(object0, threadLocal0);
    }

    public static q1 asContextElement$default(ThreadLocal threadLocal0, Object object0, int v, Object object1) {
        if((v & 1) != 0) {
            object0 = threadLocal0.get();
        }
        return r1.asContextElement(threadLocal0, object0);
    }

    public static final Object ensurePresent(ThreadLocal threadLocal0, d d0) {
        if(d0.getContext().get(new U(threadLocal0)) == null) {
            throw new IllegalStateException(("ThreadLocal " + threadLocal0 + " is missing from context " + d0.getContext()).toString());
        }
        return L.INSTANCE;
    }

    public static final Object isPresent(ThreadLocal threadLocal0, d d0) {
        return d0.getContext().get(new U(threadLocal0)) == null ? a.boxBoolean(false) : a.boxBoolean(true);
    }
}

