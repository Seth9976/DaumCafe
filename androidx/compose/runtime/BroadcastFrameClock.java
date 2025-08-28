package androidx.compose.runtime;

import O7.f;
import U7.a;
import U7.p;
import java.util.ArrayList;
import java.util.concurrent.CancellationException;
import kotlin.L;
import kotlin.Result;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.k;
import kotlin.coroutines.l;
import kotlin.coroutines.m;
import kotlin.jvm.internal.s;
import kotlin.r;

public final class BroadcastFrameClock implements u0 {
    public static final int $stable = 8;
    public final a b;
    public final Object c;
    public Throwable d;
    public ArrayList e;
    public ArrayList f;
    public final AtomicInt g;

    public BroadcastFrameClock() {
        this(null, 1, null);
    }

    public BroadcastFrameClock(a a0) {
        super();
        this.b = a0;
        this.c = new Object();
        this.e = new ArrayList();
        this.f = new ArrayList();
        this.g = new AtomicInt(0);
    }

    public BroadcastFrameClock(a a0, int v, s s0) {
        if((v & 1) != 0) {
            a0 = null;
        }
        this(a0);
    }

    public final void a(Throwable throwable0) {
        Object object0 = this.c;
        __monitor_enter(object0);
        try {
            if(this.d == null) {
                this.d = throwable0;
                ArrayList arrayList0 = this.e;
                int v = arrayList0.size();
                for(int v1 = 0; v1 < v; ++v1) {
                    ((h)arrayList0.get(v1)).getContinuation().resumeWith(Result.constructor-impl(r.createFailure(throwable0)));
                }
                this.e.clear();
                this.g.set(0);
                goto label_17;
            }
            goto label_19;
        }
        catch(Throwable throwable1) {
        }
        __monitor_exit(object0);
        throw throwable1;
    label_17:
        __monitor_exit(object0);
        return;
    label_19:
        __monitor_exit(object0);
    }

    public final void cancel(CancellationException cancellationException0) {
        this.a(cancellationException0);
    }

    public static void cancel$default(BroadcastFrameClock broadcastFrameClock0, CancellationException cancellationException0, int v, Object object0) {
        if((v & 1) != 0) {
            cancellationException0 = new CancellationException("clock cancelled");
        }
        broadcastFrameClock0.cancel(cancellationException0);
    }

    @Override  // androidx.compose.runtime.u0
    public Object fold(Object object0, p p0) {
        return s0.fold(this, object0, p0);
    }

    @Override  // androidx.compose.runtime.u0
    public k get(l l0) {
        return s0.get(this, l0);
    }

    public final boolean getHasAwaiters() {
        return this.g.get() != 0;
    }

    @Override  // androidx.compose.runtime.u0
    public l getKey() {
        return u0.super.getKey();
    }

    @Override  // androidx.compose.runtime.u0
    public m minusKey(l l0) {
        return s0.minusKey(this, l0);
    }

    @Override  // androidx.compose.runtime.u0
    public m plus(m m0) {
        return s0.plus(this, m0);
    }

    public final void sendFrame(long v) {
        Object object0 = this.c;
        __monitor_enter(object0);
        try {
            ArrayList arrayList0 = this.e;
            this.e = this.f;
            this.f = arrayList0;
            this.g.set(0);
            int v2 = arrayList0.size();
            for(int v1 = 0; v1 < v2; ++v1) {
                ((h)arrayList0.get(v1)).resume(v);
            }
            arrayList0.clear();
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
    }

    @Override  // androidx.compose.runtime.u0
    public Object withFrameNanos(U7.l l0, d d0) {
        kotlinx.coroutines.s s0 = new kotlinx.coroutines.s(IntrinsicsKt__IntrinsicsJvmKt.intercepted(d0), 1);
        s0.initCancellability();
        h h0 = new h(l0, s0);
        Object object0 = this.c;
        __monitor_enter(object0);
        try {
            Throwable throwable1 = this.d;
            if(throwable1 == null) {
                goto label_10;
            }
            else {
                s0.resumeWith(Result.constructor-impl(r.createFailure(throwable1)));
                goto label_8;
            }
            goto label_25;
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
    label_8:
        __monitor_exit(object0);
        goto label_25;
        try {
        label_10:
            boolean z = this.e.isEmpty();
            this.e.add(h0);
            if(z) {
                this.g.set(1);
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
        s0.invokeOnCancellation(new U7.l(h0) {
            final h $awaiter;

            {
                BroadcastFrameClock.this = broadcastFrameClock0;
                this.$awaiter = h0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((Throwable)object0));
                return L.INSTANCE;
            }

            public final void invoke(Throwable throwable0) {
                Object object0 = BroadcastFrameClock.this.c;
                BroadcastFrameClock broadcastFrameClock0 = BroadcastFrameClock.this;
                __monitor_enter(object0);
                try {
                    broadcastFrameClock0.e.remove(this.$awaiter);
                    if(broadcastFrameClock0.e.isEmpty()) {
                        broadcastFrameClock0.g.set(0);
                    }
                }
                catch(Throwable throwable1) {
                    __monitor_exit(object0);
                    throw throwable1;
                }
                __monitor_exit(object0);
            }
        });
        if(z && this.b != null) {
            try {
                this.b.invoke();
            }
            catch(Throwable throwable2) {
                this.a(throwable2);
            }
        }
    label_25:
        Object object1 = s0.getResult();
        if(object1 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()) {
            f.probeCoroutineSuspended(d0);
        }
        return object1;
    }
}

