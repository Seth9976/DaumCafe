package androidx.compose.foundation.lazy.layout;

import U7.l;
import java.util.List;
import kotlin.collections.h0;
import kotlin.jvm.internal.s;

public final class c0 {
    public static final int $stable;
    public final r0 a;
    public final l b;
    public final o0 c;
    public n0 d;

    public c0() {
        this(null, null, 3, null);
    }

    public c0(r0 r00, l l0) {
        super();
        this.a = r00;
        this.b = l0;
        this.c = new o0();
    }

    public c0(r0 r00, l l0, int v, s s0) {
        if((v & 1) != 0) {
            r00 = null;
        }
        if((v & 2) != 0) {
            l0 = null;
        }
        this(r00, l0);
    }

    public static final o0 access$getPrefetchMetrics$p(c0 c00) {
        return c00.c;
    }

    public final List collectNestedPrefetchRequests$foundation_release() {
        l l0 = this.b;
        if(l0 == null) {
            return h0.emptyList();
        }
        a0 a00 = new a0(this);
        l0.invoke(a00);
        return a00.getRequests();
    }

    public final n0 getPrefetchHandleProvider$foundation_release() {
        return this.d;
    }

    public final r0 getPrefetchScheduler$foundation_release() {
        return this.a;
    }

    public final b0 schedulePrefetch(int v) {
        return this.schedulePrefetch-0kLqBqw(v, d0.access$getZeroConstraints$p());
    }

    public final b0 schedulePrefetch-0kLqBqw(int v, long v1) {
        n0 n00 = this.d;
        if(n00 != null) {
            b0 b00 = n00.schedulePrefetch-VKLhPVY(v, v1, this.c);
            if(b00 != null) {
                return b00;
            }
        }
        return f.INSTANCE;
    }

    public final void setPrefetchHandleProvider$foundation_release(n0 n00) {
        this.d = n00;
    }
}

