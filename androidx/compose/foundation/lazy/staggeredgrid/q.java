package androidx.compose.foundation.lazy.staggeredgrid;

import Z7.B;
import androidx.compose.foundation.lazy.layout.N;
import androidx.compose.foundation.lazy.layout.P;
import androidx.compose.foundation.lazy.layout.Q;
import androidx.compose.foundation.lazy.layout.S;
import androidx.compose.foundation.lazy.layout.T;
import g0.c;
import java.util.List;

public abstract class q implements T {
    public static final int $stable = 8;
    public final boolean a;
    public final g b;
    public final P c;
    public final y d;

    public q(boolean z, g g0, P p0, y y0) {
        super();
        this.a = z;
        this.b = g0;
        this.c = p0;
        this.d = y0;
    }

    public abstract t createItem-pitSLOA(int arg1, int arg2, int arg3, Object arg4, Object arg5, List arg6, long arg7);

    @Override  // androidx.compose.foundation.lazy.layout.T
    public S getAndMeasure--hBUhpc(int v, int v1, int v2, long v3) {
        return this.getAndMeasure--hBUhpc(v, v1, v2, v3);
    }

    public t getAndMeasure--hBUhpc(int v, int v1, int v2, long v3) {
        return this.createItem-pitSLOA(v, v1, v2, ((LazyStaggeredGridItemProviderImpl)this.b).getKey(v), ((LazyStaggeredGridItemProviderImpl)this.b).getContentType(v), ((Q)this.c).measure-0kLqBqw(v, v3), v3);
    }

    public final t getAndMeasure-jy6DScQ(int v, long v1) {
        long v6;
        int v4;
        Object object0 = ((LazyStaggeredGridItemProviderImpl)this.b).getKey(v);
        Object object1 = ((LazyStaggeredGridItemProviderImpl)this.b).getContentType(v);
        y y0 = this.d;
        int[] arr_v = y0.getSizes();
        int v2 = B.coerceAtMost(((int)(v1 >> 0x20)), arr_v.length - 1);
        int v3 = B.coerceAtMost(((int)(v1 & 0xFFFFFFFFL)) - ((int)(v1 >> 0x20)), arr_v.length - v2);
        if(v3 == 1) {
            v4 = y0.getSizes()[v2];
        }
        else {
            int v5 = v2 + v3 - 1;
            v4 = y0.getPositions()[v5] + y0.getSizes()[v5] - y0.getPositions()[v2];
        }
        if(this.a) {
            v6 = c.Companion.fixedWidth-OenEA2s(v4);
            return this.createItem-pitSLOA(v, v2, v3, object0, object1, ((Q)this.c).measure-0kLqBqw(v, v6), v6);
        }
        v6 = c.Companion.fixedHeight-OenEA2s(v4);
        return this.createItem-pitSLOA(v, v2, v3, object0, object1, ((Q)this.c).measure-0kLqBqw(v, v6), v6);
    }

    public final N getKeyIndexMap() {
        return ((LazyStaggeredGridItemProviderImpl)this.b).getKeyIndexMap();
    }
}

