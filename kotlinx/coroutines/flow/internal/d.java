package kotlinx.coroutines.flow.internal;

import O7.f;
import U7.p;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.m;
import kotlin.jvm.internal.M;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.internal.S;

public abstract class d {
    public static final i access$withUndispatchedContextCollector(i i0, m m0) {
        return !(i0 instanceof u ? true : i0 instanceof r) ? new UndispatchedContextCollector(i0, m0) : i0;
    }

    public static final ChannelFlow asChannelFlow(h h0) {
        ChannelFlow channelFlow0 = h0 instanceof ChannelFlow ? ((ChannelFlow)h0) : null;
        return channelFlow0 == null ? new g(h0, null, 0, null, 14, null) : channelFlow0;
    }

    public static final Object withContextUndispatched(m m0, Object object0, Object object1, p p0, kotlin.coroutines.d d0) {
        Object object3;
        Object object2 = S.updateThreadContext(m0, object1);
        try {
            v v0 = new v(d0, m0);
            object3 = p0 instanceof BaseContinuationImpl ? ((p)M.beforeCheckcastToFunctionOfArity(p0, 2)).invoke(object0, v0) : IntrinsicsKt__IntrinsicsJvmKt.wrapWithContinuationImpl(p0, object0, v0);
        }
        catch(Throwable throwable0) {
            S.restoreThreadContext(m0, object2);
            throw throwable0;
        }
        S.restoreThreadContext(m0, object2);
        if(object3 == a.getCOROUTINE_SUSPENDED()) {
            f.probeCoroutineSuspended(d0);
        }
        return object3;
    }

    public static Object withContextUndispatched$default(m m0, Object object0, Object object1, p p0, kotlin.coroutines.d d0, int v, Object object2) {
        if((v & 4) != 0) {
            object1 = S.threadContextElements(m0);
        }
        return d.withContextUndispatched(m0, object0, object1, p0, d0);
    }
}

