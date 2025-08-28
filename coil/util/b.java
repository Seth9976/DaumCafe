package coil.util;

import O7.f;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.a;
import kotlinx.coroutines.s;
import okhttp3.internal.connection.j;
import okhttp3.r;

public abstract class b {
    public static final Object await(r r0, d d0) {
        s s0 = new s(IntrinsicsKt__IntrinsicsJvmKt.intercepted(d0), 1);
        s0.initCancellability();
        coil.util.r r1 = new coil.util.r(r0, s0);
        ((j)r0).enqueue(r1);
        s0.invokeOnCancellation(r1);
        Object object0 = s0.getResult();
        if(object0 == a.getCOROUTINE_SUSPENDED()) {
            f.probeCoroutineSuspended(d0);
        }
        return object0;
    }
}

