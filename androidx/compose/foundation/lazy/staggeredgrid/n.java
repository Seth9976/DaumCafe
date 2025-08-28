package androidx.compose.foundation.lazy.staggeredgrid;

import androidx.compose.foundation.lazy.layout.P;
import androidx.compose.ui.graphics.u0;
import java.util.List;
import kotlin.jvm.internal.s;
import kotlinx.coroutines.V;

public final class n {
    public static final int $stable = 8;
    public final LazyStaggeredGridState a;
    public final List b;
    public final g c;
    public final y d;
    public final long e;
    public final boolean f;
    public final P g;
    public final int h;
    public final long i;
    public final int j;
    public final int k;
    public final boolean l;
    public final int m;
    public final V n;
    public final u0 o;
    public final m p;
    public final LazyStaggeredGridLaneInfo q;
    public final int r;

    public n(LazyStaggeredGridState lazyStaggeredGridState0, List list0, g g0, y y0, long v, boolean z, P p0, int v1, long v2, int v3, int v4, boolean z1, int v5, V v6, u0 u00, s s0) {
        super();
        this.a = lazyStaggeredGridState0;
        this.b = list0;
        this.c = g0;
        this.d = y0;
        this.e = v;
        this.f = z;
        this.g = p0;
        this.h = v1;
        this.i = v2;
        this.j = v3;
        this.k = v4;
        this.l = z1;
        this.m = v5;
        this.n = v6;
        this.o = u00;
        this.p = new m(this, z, g0, p0, y0);
        this.q = lazyStaggeredGridState0.getLaneInfo$foundation_release();
        this.r = y0.getSizes().length;
    }

    public final int getAfterContentPadding() {
        return this.k;
    }

    public final int getBeforeContentPadding() {
        return this.j;
    }

    public final long getConstraints-msEJaDk() {
        return this.e;
    }

    public final long getContentOffset-nOcc-ac() {
        return this.i;
    }

    public final V getCoroutineScope() {
        return this.n;
    }

    public final u0 getGraphicsContext() {
        return this.o;
    }

    public final g getItemProvider() {
        return this.c;
    }

    public final int getLaneCount() {
        return this.r;
    }

    public final LazyStaggeredGridLaneInfo getLaneInfo() {
        return this.q;
    }

    public final int getLaneInfo-SZVOQXA(long v) {
        return ((int)(0xFFFFFFFFL & v)) - ((int)(v >> 0x20)) == 1 ? ((int)(v >> 0x20)) : -2;
    }

    public final int getMainAxisAvailableSize() {
        return this.h;
    }

    public final int getMainAxisSpacing() {
        return this.m;
    }

    public final P getMeasureScope() {
        return this.g;
    }

    public final q getMeasuredItemProvider() {
        return this.p;
    }

    public final List getPinnedItems() {
        return this.b;
    }

    public final y getResolvedSlots() {
        return this.d;
    }

    public final boolean getReverseLayout() {
        return this.l;
    }

    public final long getSpanRange-lOCCd4c(g g0, int v, int v1) {
        boolean z = ((LazyStaggeredGridItemProviderImpl)g0).getSpanProvider().isFullSpan(v);
        int v2 = z ? this.r : 1;
        if(z) {
            v1 = 0;
        }
        return ((long)(v2 + v1)) & 0xFFFFFFFFL | ((long)v1) << 0x20;
    }

    public final LazyStaggeredGridState getState() {
        return this.a;
    }

    public final boolean isFullSpan(g g0, int v) {
        return ((LazyStaggeredGridItemProviderImpl)g0).getSpanProvider().isFullSpan(v);
    }

    public final boolean isFullSpan-SZVOQXA(long v) {
        return ((int)(0xFFFFFFFFL & v)) - ((int)(v >> 0x20)) != 1;
    }

    public final boolean isVertical() {
        return this.f;
    }
}

