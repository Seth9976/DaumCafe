package kotlinx.coroutines;

import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.m;
import kotlin.f;

public abstract class d0 {
    @f
    public static Object delay(e0 e00, long v, d d0) {
        if(v <= 0L) {
            return L.INSTANCE;
        }
        s s0 = new s(IntrinsicsKt__IntrinsicsJvmKt.intercepted(d0), 1);
        s0.initCancellability();
        e00.scheduleResumeAfterDelay(v, s0);
        Object object0 = s0.getResult();
        if(object0 == a.getCOROUTINE_SUSPENDED()) {
            O7.f.probeCoroutineSuspended(d0);
        }
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    public static l0 invokeOnTimeout(e0 e00, long v, Runnable runnable0, m m0) {
        return a0.getDefaultDelay().invokeOnTimeout(v, runnable0, m0);
    }
}

