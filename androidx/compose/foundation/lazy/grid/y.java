package androidx.compose.foundation.lazy.grid;

import Z7.B;
import androidx.compose.foundation.lazy.layout.N;
import g0.c;
import java.util.List;

public abstract class y {
    public static final int $stable = 8;
    public final boolean a;
    public final D b;
    public final int c;
    public final int d;
    public final w e;
    public final LazyGridSpanLayoutProvider f;

    public y(boolean z, D d0, int v, int v1, w w0, LazyGridSpanLayoutProvider lazyGridSpanLayoutProvider0) {
        super();
        this.a = z;
        this.b = d0;
        this.c = v;
        this.d = v1;
        this.e = w0;
        this.f = lazyGridSpanLayoutProvider0;
    }

    public final long childConstraints-JhjzzOo$foundation_release(int v, int v1) {
        int v2;
        D d0 = this.b;
        if(v1 == 1) {
            v2 = d0.getSizes()[v];
        }
        else {
            int v3 = v1 + v - 1;
            v2 = d0.getPositions()[v3] + d0.getSizes()[v3] - d0.getPositions()[v];
        }
        int v4 = B.coerceAtLeast(v2, 0);
        return this.a ? c.Companion.fixedWidth-OenEA2s(v4) : c.Companion.fixedHeight-OenEA2s(v4);
    }

    public abstract x createLine(int arg1, v[] arg2, List arg3, int arg4);

    public final x getAndMeasure(int v) {
        I i0 = this.f.getLineConfiguration(v);
        int v1 = i0.getSpans().size();
        int v3 = v1 == 0 || i0.getFirstItemIndex() + v1 == this.c ? 0 : this.d;
        v[] arr_v = new v[v1];
        int v4 = 0;
        for(int v2 = 0; v2 < v1; ++v2) {
            int v5 = e.getCurrentLineSpan-impl(((e)i0.getSpans().get(v2)).unbox-impl());
            long v6 = this.childConstraints-JhjzzOo$foundation_release(v4, v5);
            v v7 = this.e.getAndMeasure-m8Kt_7k(i0.getFirstItemIndex() + v2, v6, v4, v5, v3);
            v4 += v5;
            arr_v[v2] = v7;
        }
        return this.createLine(v, arr_v, i0.getSpans(), v3);
    }

    public final N getKeyIndexMap() {
        return this.e.getKeyIndexMap();
    }

    public final int spanOf(int v) {
        int v1 = this.f.getSlotsPerLine();
        return this.f.spanOf(v, v1);
    }
}

