package kotlinx.coroutines.flow;

import O7.f;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.a;
import kotlin.jvm.internal.A;
import kotlinx.coroutines.flow.internal.b;
import kotlinx.coroutines.flow.internal.c;
import kotlinx.coroutines.internal.N;
import kotlinx.coroutines.internal.h;
import kotlinx.coroutines.s;

public final class g0 extends c {
    public final AtomicReference a;

    public g0() {
        super();
        this.a = new AtomicReference(null);
    }

    @Override  // kotlinx.coroutines.flow.internal.c
    public boolean allocateLocked(Object object0) {
        return this.allocateLocked(((StateFlowImpl)object0));
    }

    public boolean allocateLocked(StateFlowImpl stateFlowImpl0) {
        AtomicReference atomicReference0 = this.a;
        if(h.getValue(atomicReference0) != null) {
            return false;
        }
        h.setValue(atomicReference0, f0.a);
        return true;
    }

    public final Object awaitPending(d d0) {
        s s0 = new s(IntrinsicsKt__IntrinsicsJvmKt.intercepted(d0), 1);
        s0.initCancellability();
        AtomicReference atomicReference0 = this.a;
        N n0 = f0.a;
        while(!atomicReference0.compareAndSet(n0, s0)) {
            if(atomicReference0.get() != n0) {
                s0.resumeWith(L.INSTANCE);
                break;
            }
            if(false) {
                break;
            }
        }
        Object object0 = s0.getResult();
        if(object0 == a.getCOROUTINE_SUSPENDED()) {
            f.probeCoroutineSuspended(d0);
        }
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    @Override  // kotlinx.coroutines.flow.internal.c
    public d[] freeLocked(Object object0) {
        return this.freeLocked(((StateFlowImpl)object0));
    }

    public d[] freeLocked(StateFlowImpl stateFlowImpl0) {
        h.setValue(this.a, null);
        return b.EMPTY_RESUMES;
    }

    public final void makePending() {
        AtomicReference atomicReference0 = this.a;
        while(true) {
            Object object0 = h.getValue(atomicReference0);
            if(object0 == null) {
                return;
            }
            if(object0 == f0.b) {
                return;
            }
            if(object0 == f0.a) {
                N n0 = f0.b;
                do {
                    if(atomicReference0.compareAndSet(object0, n0)) {
                        return;
                    }
                }
                while(atomicReference0.get() == object0);
            }
            else {
                N n1 = f0.a;
                do {
                    if(atomicReference0.compareAndSet(object0, n1)) {
                        ((s)object0).resumeWith(L.INSTANCE);
                        return;
                    }
                }
                while(atomicReference0.get() == object0);
            }
        }
    }

    public final boolean takePending() {
        Object object0 = this.a.getAndSet(f0.a);
        A.checkNotNull(object0);
        return object0 == f0.b;
    }
}

