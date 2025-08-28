package androidx.compose.foundation.lazy;

import androidx.compose.foundation.lazy.layout.P;
import androidx.compose.foundation.lazy.layout.Q;
import androidx.compose.ui.e;
import androidx.compose.ui.f;
import androidx.compose.ui.unit.LayoutDirection;
import java.util.List;

public final class m extends q {
    public final boolean d;
    public final P e;
    public final int f;
    public final int g;
    public final e h;
    public final f i;
    public final boolean j;
    public final int k;
    public final int l;
    public final long m;
    public final LazyListState n;

    public m(long v, boolean z, LazyListItemProviderImpl lazyListItemProviderImpl0, P p0, int v1, int v2, e e0, f f0, boolean z1, int v3, int v4, long v5, LazyListState lazyListState0) {
        this.d = z;
        this.e = p0;
        this.f = v1;
        this.g = v2;
        this.h = e0;
        this.i = f0;
        this.j = z1;
        this.k = v3;
        this.l = v4;
        this.m = v5;
        this.n = lazyListState0;
        super(v, z, lazyListItemProviderImpl0, p0, null);
    }

    @Override  // androidx.compose.foundation.lazy.q
    public p createItem-X9ElhV4(int v, Object object0, Object object1, List list0, long v1) {
        LayoutDirection layoutDirection0 = ((Q)this.e).getLayoutDirection();
        return new p(v, list0, this.d, this.h, this.i, layoutDirection0, this.j, this.k, this.l, (v == this.f - 1 ? 0 : this.g), this.m, object0, object1, this.n.getItemAnimator$foundation_release(), v1, null);
    }
}

