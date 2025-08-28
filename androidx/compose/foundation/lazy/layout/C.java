package androidx.compose.foundation.lazy.layout;

import android.view.Choreographer.FrameCallback;
import android.view.Choreographer;
import android.view.View;
import androidx.compose.runtime.collection.e;
import androidx.compose.runtime.p1;

public final class c implements Choreographer.FrameCallback, r0, p1, Runnable {
    public static final int $stable;
    public static final a Companion;
    public final View b;
    public final e c;
    public boolean d;
    public final Choreographer e;
    public boolean f;
    public long g;
    public static long h;

    static {
        c.Companion = new a(null);
        c.$stable = 8;
    }

    public c(View view0) {
        super();
        this.b = view0;
        this.c = new e(new p0[16], 0);
        this.e = Choreographer.getInstance();
        a.access$calculateFrameIntervalIfNeeded(c.Companion, view0);
    }

    public static final long access$getFrameIntervalNs$cp() {
        return c.h;
    }

    public static final void access$setFrameIntervalNs$cp(long v) {
        c.h = v;
    }

    @Override  // android.view.Choreographer$FrameCallback
    public void doFrame(long v) {
        if(this.f) {
            this.g = v;
            this.b.post(this);
        }
    }

    @Override  // androidx.compose.runtime.p1
    public void onAbandoned() {
    }

    @Override  // androidx.compose.runtime.p1
    public void onForgotten() {
        this.f = false;
        this.b.removeCallbacks(this);
        this.e.removeFrameCallback(this);
    }

    @Override  // androidx.compose.runtime.p1
    public void onRemembered() {
        this.f = true;
    }

    @Override
    public void run() {
        e e0 = this.c;
        if(!e0.isEmpty() && this.d && this.f && this.b.getWindowVisibility() == 0) {
            b b0 = new b(this.g + c.h);
            boolean z = false;
            while(e0.isNotEmpty() && !z) {
                if(Long.compare(b0.availableTimeNanos(), 0L) <= 0 || ((m0)(((p0)e0.getContent()[0]))).execute(b0)) {
                    z = true;
                }
                else {
                    e0.removeAt(0);
                }
            }
            if(z) {
                this.e.postFrameCallback(this);
                return;
            }
            this.d = false;
            return;
        }
        this.d = false;
    }

    @Override  // androidx.compose.foundation.lazy.layout.r0
    public void schedulePrefetch(p0 p00) {
        this.c.add(p00);
        if(!this.d) {
            this.d = true;
            this.b.post(this);
        }
    }
}

