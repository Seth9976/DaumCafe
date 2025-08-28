package androidx.compose.runtime;

import O7.f;
import U7.p;
import android.view.Choreographer.FrameCallback;
import android.view.Choreographer;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.k;
import kotlin.coroutines.l;
import kotlin.coroutines.m;
import kotlinx.coroutines.j0;
import kotlinx.coroutines.j;
import kotlinx.coroutines.s;

public final class DefaultChoreographerFrameClock implements u0 {
    public static final DefaultChoreographerFrameClock INSTANCE;
    public static final Choreographer b;

    static {
        DefaultChoreographerFrameClock.INSTANCE = new DefaultChoreographerFrameClock();  // 初始化器: Ljava/lang/Object;-><init>()V
        DefaultChoreographerFrameClock.b = (Choreographer)j.runBlocking(j0.getMain().getImmediate(), new DefaultChoreographerFrameClock.choreographer.1(null));
    }

    @Override  // androidx.compose.runtime.u0
    public Object fold(Object object0, p p0) {
        return s0.fold(this, object0, p0);
    }

    @Override  // androidx.compose.runtime.u0
    public k get(l l0) {
        return s0.get(this, l0);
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

    @Override  // androidx.compose.runtime.u0
    public Object withFrameNanos(U7.l l0, d d0) {
        s s0 = new s(IntrinsicsKt__IntrinsicsJvmKt.intercepted(d0), 1);
        s0.initCancellability();
        P p0 = new P(s0, l0);
        DefaultChoreographerFrameClock.b.postFrameCallback(p0);
        s0.invokeOnCancellation(new U7.l() {
            final Choreographer.FrameCallback $callback;

            {
                this.$callback = choreographer$FrameCallback0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((Throwable)object0));
                return L.INSTANCE;
            }

            public final void invoke(Throwable throwable0) {
                DefaultChoreographerFrameClock.b.removeFrameCallback(this.$callback);
            }
        });
        Object object0 = s0.getResult();
        if(object0 == a.getCOROUTINE_SUSPENDED()) {
            f.probeCoroutineSuspended(d0);
        }
        return object0;
    }
}

