package kotlinx.coroutines;

import G8.b;
import O7.f;
import U7.p;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;

public abstract class o1 {
    public static final D SupervisorJob(N0 n00) {
        return new n1(n00);
    }

    public static D SupervisorJob$default(N0 n00, int v, Object object0) {
        if((v & 1) != 0) {
            n00 = null;
        }
        return o1.SupervisorJob(n00);
    }

    public static N0 SupervisorJob$default(N0 n00, int v, Object object0) {
        if((v & 1) != 0) {
            n00 = null;
        }
        return o1.SupervisorJob(n00);
    }

    public static final Object supervisorScope(p p0, d d0) {
        m1 m10 = new m1(d0.getContext(), d0);
        Object object0 = b.startUndispatchedOrReturn(m10, m10, p0);
        if(object0 == a.getCOROUTINE_SUSPENDED()) {
            f.probeCoroutineSuspended(d0);
        }
        return object0;
    }
}

