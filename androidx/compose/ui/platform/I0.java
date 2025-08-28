package androidx.compose.ui.platform;

import android.os.Handler;
import android.view.Choreographer.FrameCallback;
import android.view.Choreographer;
import androidx.compose.runtime.u0;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.v;
import kotlin.coroutines.m;
import kotlin.jvm.internal.s;
import kotlin.l;
import kotlin.n;
import kotlinx.coroutines.L;

public final class i0 extends L {
    public static final int $stable;
    public static final g0 Companion;
    public final Choreographer b;
    public final Handler c;
    public final Object d;
    public final v e;
    public ArrayList f;
    public ArrayList g;
    public boolean h;
    public boolean i;
    public final h0 j;
    public final AndroidUiFrameClock k;
    public static final l l;
    public static final f0 m;

    static {
        i0.Companion = new g0(null);
        i0.$stable = 8;
        i0.l = n.lazy(AndroidUiDispatcher.Companion.Main.2.INSTANCE);
        i0.m = new f0();  // 初始化器: Ljava/lang/ThreadLocal;-><init>()V
    }

    public i0(Choreographer choreographer0, Handler handler0, s s0) {
        super();
        this.b = choreographer0;
        this.c = handler0;
        this.d = new Object();
        this.e = new v();
        this.f = new ArrayList();
        this.g = new ArrayList();
        this.j = new h0(this);
        this.k = new AndroidUiFrameClock(choreographer0, this);
    }

    public static final ThreadLocal access$getCurrentThread$cp() {
        return i0.m;
    }

    public static final Handler access$getHandler$p(i0 i00) {
        return i00.c;
    }

    public static final Object access$getLock$p(i0 i00) {
        return i00.d;
    }

    public static final l access$getMain$delegate$cp() {
        return i0.l;
    }

    public static final List access$getToRunOnFrame$p(i0 i00) {
        return i00.f;
    }

    public static final void access$performFrameDispatch(i0 i00, long v) {
        Object object0 = i00.d;
        __monitor_enter(object0);
        if(!i00.i) {
            __monitor_exit(object0);
            return;
        }
        i00.i = false;
        ArrayList arrayList0 = i00.f;
        i00.f = i00.g;
        i00.g = arrayList0;
        __monitor_exit(object0);
        int v2 = arrayList0.size();
        for(int v1 = 0; v1 < v2; ++v1) {
            ((Choreographer.FrameCallback)arrayList0.get(v1)).doFrame(v);
        }
        arrayList0.clear();
    }

    public static final void access$performTrampolineDispatch(i0 i00) {
        boolean z;
        Runnable runnable0;
        do {
            Object object0 = i00.d;
            __monitor_enter(object0);
            try {
                runnable0 = (Runnable)i00.e.removeFirstOrNull();
            }
            catch(Throwable throwable0) {
                __monitor_exit(object0);
                throw throwable0;
            }
            __monitor_exit(object0);
            while(runnable0 != null) {
                runnable0.run();
                Object object1 = i00.d;
                __monitor_enter(object1);
                try {
                    runnable0 = (Runnable)i00.e.removeFirstOrNull();
                }
                catch(Throwable throwable1) {
                    __monitor_exit(object1);
                    throw throwable1;
                }
                __monitor_exit(object1);
            }
            Object object2 = i00.d;
            __monitor_enter(object2);
            try {
                if(i00.e.isEmpty()) {
                    z = false;
                    i00.h = false;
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

    public static final void access$setScheduledFrameDispatch$p(i0 i00, boolean z) {
        i00.i = z;
    }

    @Override  // kotlinx.coroutines.L
    public void dispatch(m m0, Runnable runnable0) {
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

    public final void postFrameCallback$ui_release(Choreographer.FrameCallback choreographer$FrameCallback0) {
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

    public final void removeFrameCallback$ui_release(Choreographer.FrameCallback choreographer$FrameCallback0) {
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

