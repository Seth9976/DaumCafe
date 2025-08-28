package kotlinx.coroutines.android;

import U7.l;
import Z7.B;
import android.os.Handler;
import android.os.Looper;
import androidx.datastore.core.A;
import java.util.concurrent.CancellationException;
import kotlin.L;
import kotlin.coroutines.m;
import kotlin.jvm.internal.s;
import kotlinx.coroutines.Q0;
import kotlinx.coroutines.c1;
import kotlinx.coroutines.f1;
import kotlinx.coroutines.j0;
import kotlinx.coroutines.l0;
import kotlinx.coroutines.r;

public final class HandlerContext extends d {
    public final Handler b;
    public final String c;
    public final boolean d;
    public final HandlerContext e;

    public HandlerContext(Handler handler0, String s) {
        this(handler0, s, false);
    }

    public HandlerContext(Handler handler0, String s, int v, s s1) {
        if((v & 2) != 0) {
            s = null;
        }
        this(handler0, s);
    }

    public HandlerContext(Handler handler0, String s, boolean z) {
        super(null);
        this.b = handler0;
        this.c = s;
        this.d = z;
        this.e = z ? this : new HandlerContext(handler0, s, true);
    }

    public final void a(m m0, Runnable runnable0) {
        Q0.cancel(m0, new CancellationException("The task was rejected, the handler underlying the dispatcher \'" + this + "\' was closed"));
        j0.getIO().dispatch(m0, runnable0);
    }

    @Override  // kotlinx.coroutines.L
    public void dispatch(m m0, Runnable runnable0) {
        if(!this.b.post(runnable0)) {
            this.a(m0, runnable0);
        }
    }

    @Override
    public boolean equals(Object object0) {
        return object0 instanceof HandlerContext && ((HandlerContext)object0).b == this.b && ((HandlerContext)object0).d == this.d;
    }

    public HandlerContext getImmediate() {
        return this.e;
    }

    @Override  // kotlinx.coroutines.android.d
    public d getImmediate() {
        return this.getImmediate();
    }

    @Override  // kotlinx.coroutines.c1
    public c1 getImmediate() {
        return this.getImmediate();
    }

    @Override
    public int hashCode() {
        int v = System.identityHashCode(this.b);
        return this.d ? v ^ 0x4CF : v ^ 0x4D5;
    }

    @Override  // kotlinx.coroutines.android.d
    public l0 invokeOnTimeout(long v, Runnable runnable0, m m0) {
        if(this.b.postDelayed(runnable0, B.coerceAtMost(v, 0x3FFFFFFFFFFFFFFFL))) {
            return new A(1, this, runnable0);
        }
        this.a(m0, runnable0);
        return f1.INSTANCE;
    }

    // 去混淆评级： 低(20)
    @Override  // kotlinx.coroutines.L
    public boolean isDispatchNeeded(m m0) {
        return !this.d || !kotlin.jvm.internal.A.areEqual(Looper.myLooper(), this.b.getLooper());
    }

    @Override  // kotlinx.coroutines.android.d
    public void scheduleResumeAfterDelay(long v, r r0) {
        c c0 = new c(r0, this);
        if(this.b.postDelayed(c0, B.coerceAtMost(v, 0x3FFFFFFFFFFFFFFFL))) {
            r0.invokeOnCancellation(new l(c0) {
                final Runnable $block;

                {
                    HandlerContext.this = handlerContext0;
                    this.$block = runnable0;
                    super(1);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    this.invoke(((Throwable)object0));
                    return L.INSTANCE;
                }

                public final void invoke(Throwable throwable0) {
                    HandlerContext.this.b.removeCallbacks(this.$block);
                }
            });
            return;
        }
        this.a(r0.getContext(), c0);
    }

    @Override  // kotlinx.coroutines.c1
    public String toString() {
        c1 c11;
        String s;
        c1 c10 = j0.getMain();
        if(this == c10) {
            s = "Dispatchers.Main";
        }
        else {
            try {
                c11 = null;
                c11 = c10.getImmediate();
            }
            catch(UnsupportedOperationException unused_ex) {
            }
            s = this == c11 ? "Dispatchers.Main.immediate" : null;
        }
        if(s == null) {
            s = this.c == null ? this.b.toString() : this.c;
            return this.d ? s + ".immediate" : s;
        }
        return s;
    }
}

