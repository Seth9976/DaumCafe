package androidx.compose.ui.platform;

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
    public final i0 c;

    public AndroidUiFrameClock(Choreographer choreographer0) {
        this(choreographer0, null);
    }

    public AndroidUiFrameClock(Choreographer choreographer0, i0 i00) {
        super();
        this.b = choreographer0;
        this.c = i00;
    }

    @Override  // androidx.compose.runtime.u0
    public Object fold(Object object0, p p0) {
        return s0.fold(this, object0, p0);
    }

    @Override  // androidx.compose.runtime.u0
    public k get(l l0) {
        return s0.get(this, l0);
    }

    public final Choreographer getChoreographer() {
        return this.b;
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
        i0 i00 = this.c;
        if(i00 == null) {
            k k0 = d0.getContext().get(g.Key);
            i00 = k0 instanceof i0 ? ((i0)k0) : null;
        }
        s s0 = new s(IntrinsicsKt__IntrinsicsJvmKt.intercepted(d0), 1);
        s0.initCancellability();
        k0 k00 = new k0(s0, this, l0);
        if(i00 == null || !A.areEqual(i00.getChoreographer(), this.getChoreographer())) {
            this.getChoreographer().postFrameCallback(k00);
            s0.invokeOnCancellation(new U7.l(k00) {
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
                    AndroidUiFrameClock.this.getChoreographer().removeFrameCallback(this.$callback);
                }
            });
        }
        else {
            i00.postFrameCallback$ui_release(k00);
            s0.invokeOnCancellation(new U7.l(k00) {
                final Choreographer.FrameCallback $callback;
                final i0 $uiDispatcher;

                {
                    this.$uiDispatcher = i00;
                    this.$callback = choreographer$FrameCallback0;
                    super(1);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    this.invoke(((Throwable)object0));
                    return L.INSTANCE;
                }

                public final void invoke(Throwable throwable0) {
                    this.$uiDispatcher.removeFrameCallback$ui_release(this.$callback);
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

