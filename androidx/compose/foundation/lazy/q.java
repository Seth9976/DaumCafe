package androidx.compose.foundation.lazy;

import androidx.compose.foundation.lazy.layout.N;
import androidx.compose.foundation.lazy.layout.P;
import androidx.compose.foundation.lazy.layout.Q;
import androidx.compose.foundation.lazy.layout.S;
import androidx.compose.foundation.lazy.layout.T;
import g0.c;
import g0.d;
import java.util.List;
import kotlin.jvm.internal.s;

public abstract class q implements T {
    public static final int $stable;
    public final l a;
    public final P b;
    public final long c;

    public q(long v, boolean z, l l0, P p0, s s0) {
        super();
        this.a = l0;
        this.b = p0;
        int v1 = 0x7FFFFFFF;
        int v2 = z ? c.getMaxWidth-impl(v) : 0x7FFFFFFF;
        if(!z) {
            v1 = c.getMaxHeight-impl(v);
        }
        this.c = d.Constraints$default(0, v2, 0, v1, 5, null);
    }

    public abstract p createItem-X9ElhV4(int arg1, Object arg2, Object arg3, List arg4, long arg5);

    @Override  // androidx.compose.foundation.lazy.layout.T
    public S getAndMeasure--hBUhpc(int v, int v1, int v2, long v3) {
        return this.getAndMeasure--hBUhpc(v, v1, v2, v3);
    }

    public p getAndMeasure--hBUhpc(int v, int v1, int v2, long v3) {
        return this.getAndMeasure-0kLqBqw(v, v3);
    }

    public final p getAndMeasure-0kLqBqw(int v, long v1) {
        return this.createItem-X9ElhV4(v, ((LazyListItemProviderImpl)this.a).getKey(v), ((LazyListItemProviderImpl)this.a).getContentType(v), ((Q)this.b).measure-0kLqBqw(v, v1), v1);
    }

    public static p getAndMeasure-0kLqBqw$default(q q0, int v, long v1, int v2, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getAndMeasure-0kLqBqw");
        }
        if((v2 & 2) != 0) {
            v1 = q0.c;
        }
        return q0.getAndMeasure-0kLqBqw(v, v1);
    }

    public final long getChildConstraints-msEJaDk() {
        return this.c;
    }

    public final N getKeyIndexMap() {
        return ((LazyListItemProviderImpl)this.a).getKeyIndexMap();
    }
}

