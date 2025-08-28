package app.cash.molecule;

import android.os.Handler;
import android.view.Choreographer.FrameCallback;
import android.view.Choreographer;
import androidx.compose.runtime.u0;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.v;
import kotlin.coroutines.m;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.l;
import kotlin.n;
import kotlinx.coroutines.L;

public final class c extends L {
    public static final int $stable;
    public static final a Companion;
    public final Choreographer b;
    public final Handler c;
    public final Object d;
    public final v e;
    public ArrayList f;
    public ArrayList g;
    public boolean h;
    public boolean i;
    public final b j;
    public final AndroidUiFrameClock k;
    public static final l l;

    static {
        c.Companion = new a(null);
        c.$stable = 8;
        c.l = n.lazy(AndroidUiDispatcher.Companion.Main.2.INSTANCE);
    }

    public c(Choreographer choreographer0, Handler handler0, s s0) {
        super();
        this.b = choreographer0;
        this.c = handler0;
        this.d = new Object();
        this.e = new v();
        this.f = new ArrayList();
        this.g = new ArrayList();
        this.j = new b(this);
        this.k = new AndroidUiFrameClock(choreographer0);
    }

    public static final Handler access$getHandler$p(c c0) {
        return c0.c;
    }

    public static final Object access$getLock$p(c c0) {
        return c0.d;
    }

    public static final l access$getMain$delegate$cp() {
        return c.l;
    }

    public static final List access$getToRunOnFrame$p(c c0) {
        return c0.f;
    }

    public static final void access$performFrameDispatch(c c0, long v) {
        Object object0 = c0.d;
        __monitor_enter(object0);
        if(!c0.i) {
            __monitor_exit(object0);
            return;
        }
        c0.i = false;
        ArrayList arrayList0 = c0.f;
        c0.f = c0.g;
        c0.g = arrayList0;
        __monitor_exit(object0);
        int v2 = arrayList0.size();
        for(int v1 = 0; v1 < v2; ++v1) {
            ((Choreographer.FrameCallback)arrayList0.get(v1)).doFrame(v);
        }
        arrayList0.clear();
    }

    public static final void access$performTrampolineDispatch(c c0) {
        boolean z;
        Runnable runnable0;
        do {
            Object object0 = c0.d;
            __monitor_enter(object0);
            try {
                runnable0 = (Runnable)c0.e.removeFirstOrNull();
            }
            catch(Throwable throwable0) {
                __monitor_exit(object0);
                throw throwable0;
            }
            __monitor_exit(object0);
            while(runnable0 != null) {
                runnable0.run();
                Object object1 = c0.d;
                __monitor_enter(object1);
                try {
                    runnable0 = (Runnable)c0.e.removeFirstOrNull();
                }
                catch(Throwable throwable1) {
                    __monitor_exit(object1);
                    throw throwable1;
                }
                __monitor_exit(object1);
            }
            Object object2 = c0.d;
            __monitor_enter(object2);
            try {
                if(c0.e.isEmpty()) {
                    z = false;
                    c0.h = false;
                }
                else {
                    z = true;
                }
            }
            catch(Throwable throwable2) {
                __monitor_exit(object2);
                throw throwable2;
            }
            __monitor_exit(object2);
        }
        while(z);
    }

    public static final void access$setScheduledFrameDispatch$p(c c0, boolean z) {
        c0.i = z;
    }

    @Override  // kotlinx.coroutines.L
    public void dispatch(m m0, Runnable runnable0) {
        A.checkNotNullParameter(m0, "context");
        A.checkNotNullParameter(runnable0, "block");
        Object object0 = this.d;
        __monitor_enter(object0);
        try {
            this.e.addLast(runnable0);
            if(!this.h) {
                this.h = true;
                this.c.post(this.j);
                if(!this.i) {
                    this.i = true;
                    this.b.postFrameCallback(this.j);
                }
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
    }

    public final Choreographer getChoreographer() {
        return this.b;
    }

    public final u0 getFrameClock() {
        return this.k;
    }

    public final void postFrameCallback$molecule_runtime_release(Choreographer.FrameCallback choreographer$FrameCallback0) {
        A.checkNotNullParameter(choreographer$FrameCallback0, "callback");
        Object object0 = this.d;
        __monitor_enter(object0);
        try {
            this.f.add(choreographer$FrameCallback0);
            if(!this.i) {
                this.i = true;
                this.b.postFrameCallback(this.j);
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
    }

    public final void removeFrameCallback$molecule_runtime_release(Choreographer.FrameCallback choreographer$FrameCallback0) {
        A.checkNotNullParameter(choreographer$FrameCallback0, "callback");
        Object object0 = this.d;
        __monitor_enter(object0);
        try {
            this.f.remove(choreographer$FrameCallback0);
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
    }
}

