package app.cash.molecule;

import O7.f;
import U7.p;
import android.view.Choreographer.FrameCallback;
import android.view.Choreographer;
import androidx.compose.runtime.s0;
import androidx.compose.runtime.u0;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.g;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.k;
import kotlin.coroutines.l;
import kotlin.coroutines.m;
import kotlin.jvm.internal.A;
import kotlinx.coroutines.s;

public final class AndroidUiFrameClock implements u0 {
    public static final int $stable = 8;
    public final Choreographer b;

    public AndroidUiFrameClock(Choreographer choreographer0) {
        A.checkNotNullParameter(choreographer0, "choreographer");
        super();
        this.b = choreographer0;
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
        k k0 = d0.getContext().get(g.Key);
        c c0 = k0 instanceof c ? ((c)k0) : null;
        s s0 = new s(IntrinsicsKt__IntrinsicsJvmKt.intercepted(d0), 1);
        s0.initCancellability();
        e e0 = new e(s0, this, l0);
        if(c0 == null || !A.areEqual(c0.getChoreographer(), this.b)) {
            this.b.postFrameCallback(e0);
            s0.invokeOnCancellation(new U7.l(e0) {
                final Choreographer.FrameCallback $callback;

                {
                    AndroidUiFrameClock.this = androidUiFrameClock0;
                    this.$callback = choreographer$FrameCallback0;
                    super(1);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    this.invoke(((Throwable)object0));
                    return L.INSTANCE;
                }

                public final void invoke(Throwable throwable0) {
                    AndroidUiFrameClock.this.b.removeFrameCallback(this.$callback);
                }
            });
        }
        else {
            c0.postFrameCallback$molecule_runtime_release(e0);
            s0.invokeOnCancellation(new U7.l(e0) {
                final Choreographer.FrameCallback $callback;
                final c $uiDispatcher;

                {
                    this.$uiDispatcher = c0;
                    this.$callback = choreographer$FrameCallback0;
                    super(1);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    this.invoke(((Throwable)object0));
                    return L.INSTANCE;
                }

                public final void invoke(Throwable throwable0) {
                    this.$uiDispatcher.removeFrameCallback$molecule_runtime_release(this.$callback);
                }
            });
        }
        Object object0 = s0.getResult();
        if(object0 == a.getCOROUTINE_SUSPENDED()) {
            f.probeCoroutineSuspended(d0);
        }
        return object0;
    }
}

