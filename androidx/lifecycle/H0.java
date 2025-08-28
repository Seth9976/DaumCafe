package androidx.lifecycle;

import android.app.Application;
import android.content.Context;
import android.os.Handler;
import kotlin.jvm.internal.A;

public final class h0 implements F {
    public static final d0 Companion = null;
    public static final long TIMEOUT_MS = 700L;
    public int b;
    public int c;
    public boolean d;
    public boolean e;
    public Handler f;
    public final J g;
    public final b0 h;
    public final g0 i;
    public static final h0 j;

    static {
        h0.Companion = new d0(null);
        h0.j = new h0();
    }

    public h0() {
        super();
        this.d = true;
        this.e = true;
        this.g = new J(this);
        this.h = new b0(this);
        this.i = new g0(this);
    }

    public static final j0 access$getInitializationListener$p(h0 h00) {
        return h00.i;
    }

    public static final h0 access$getNewInstance$cp() {
        return h0.j;
    }

    public final void activityPaused$lifecycle_process_release() {
        int v = this.c - 1;
        this.c = v;
        if(v == 0) {
            Handler handler0 = this.f;
            A.checkNotNull(handler0);
            handler0.postDelayed(this.h, 700L);
        }
    }

    public final void activityResumed$lifecycle_process_release() {
        int v = this.c + 1;
        this.c = v;
        if(v == 1) {
            if(this.d) {
                this.g.handleLifecycleEvent(Lifecycle.Event.ON_RESUME);
                this.d = false;
                return;
            }
            Handler handler0 = this.f;
            A.checkNotNull(handler0);
            handler0.removeCallbacks(this.h);
        }
    }

    public final void activityStarted$lifecycle_process_release() {
        int v = this.b + 1;
        this.b = v;
        if(v == 1 && this.e) {
            this.g.handleLifecycleEvent(Lifecycle.Event.ON_START);
            this.e = false;
        }
    }

    public final void activityStopped$lifecycle_process_release() {
        --this.b;
        this.dispatchStopIfNeeded$lifecycle_process_release();
    }

    public final void attach$lifecycle_process_release(Context context0) {
        A.checkNotNullParameter(context0, "context");
        this.f = new Handler();
        this.g.handleLifecycleEvent(Lifecycle.Event.ON_CREATE);
        Context context1 = context0.getApplicationContext();
        A.checkNotNull(context1, "null cannot be cast to non-null type android.app.Application");
        ((Application)context1).registerActivityLifecycleCallbacks(new f0(this));
    }

    public final void dispatchPauseIfNeeded$lifecycle_process_release() {
        if(this.c == 0) {
            this.d = true;
            this.g.handleLifecycleEvent(Lifecycle.Event.ON_PAUSE);
        }
    }

    public final void dispatchStopIfNeeded$lifecycle_process_release() {
        if(this.b == 0 && this.d) {
            this.g.handleLifecycleEvent(Lifecycle.Event.ON_STOP);
            this.e = true;
        }
    }

    public static final F get() {
        return h0.Companion.get();
    }

    @Override  // androidx.lifecycle.F
    public y getLifecycle() {
        return this.g;
    }

    public static final void init$lifecycle_process_release(Context context0) {
        h0.Companion.init$lifecycle_process_release(context0);
    }
}

