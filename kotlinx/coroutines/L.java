package kotlinx.coroutines;

import G8.b;
import O7.f;
import U7.p;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.d;
import kotlin.coroutines.g;
import kotlin.coroutines.m;
import kotlin.jvm.internal.A;
import kotlinx.coroutines.internal.S;

public abstract class l {
    public static final b0 async(V v0, m m0, CoroutineStart coroutineStart0, p p0) {
        m m1 = J.newCoroutineContext(v0, m0);
        b0 b00 = coroutineStart0.isLazy() ? new a1(m1, p0) : new c0(m1, true);
        ((a)b00).start(coroutineStart0, b00, p0);
        return b00;
    }

    public static b0 async$default(V v0, m m0, CoroutineStart coroutineStart0, p p0, int v1, Object object0) {
        if((v1 & 1) != 0) {
            m0 = EmptyCoroutineContext.INSTANCE;
        }
        if((v1 & 2) != 0) {
            coroutineStart0 = CoroutineStart.DEFAULT;
        }
        return j.async(v0, m0, coroutineStart0, p0);
    }

    public static final Object invoke(L l0, p p0, d d0) {
        return j.withContext(l0, p0, d0);
    }

    public static final N0 launch(V v0, m m0, CoroutineStart coroutineStart0, p p0) {
        m m1 = J.newCoroutineContext(v0, m0);
        N0 n00 = coroutineStart0.isLazy() ? new b1(m1, p0) : new l1(m1, true);
        ((a)n00).start(coroutineStart0, n00, p0);
        return n00;
    }

    public static N0 launch$default(V v0, m m0, CoroutineStart coroutineStart0, p p0, int v1, Object object0) {
        if((v1 & 1) != 0) {
            m0 = EmptyCoroutineContext.INSTANCE;
        }
        if((v1 & 2) != 0) {
            coroutineStart0 = CoroutineStart.DEFAULT;
        }
        return j.launch(v0, m0, coroutineStart0, p0);
    }

    public static final Object withContext(m m0, p p0, d d0) {
        Object object2;
        Object object0;
        m m1 = d0.getContext();
        m m2 = J.newCoroutineContext(m1, m0);
        Q0.ensureActive(m2);
        if(m2 == m1) {
            kotlinx.coroutines.internal.J j0 = new kotlinx.coroutines.internal.J(m2, d0);
            object0 = b.startUndispatchedOrReturn(j0, j0, p0);
        }
        else if(A.areEqual(m2.get(g.Key), m1.get(g.Key))) {
            A1 a10 = new A1(m2, d0);
            m m3 = a10.getContext();
            Object object1 = S.updateThreadContext(m3, null);
            try {
                object2 = b.startUndispatchedOrReturn(a10, a10, p0);
            }
            catch(Throwable throwable0) {
                S.restoreThreadContext(m3, object1);
                throw throwable0;
            }
            S.restoreThreadContext(m3, object1);
            object0 = object2;
        }
        else {
            f0 f00 = new f0(m2, d0);
            G8.a.startCoroutineCancellable$default(p0, f00, f00, null, 4, null);
            object0 = f00.getResult$kotlinx_coroutines_core();
        }
        if(object0 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()) {
            f.probeCoroutineSuspended(d0);
        }
        return object0;
    }
}

