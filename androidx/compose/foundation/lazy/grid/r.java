package androidx.compose.foundation.lazy.grid;

import androidx.compose.foundation.lazy.layout.P;
import androidx.compose.foundation.lazy.layout.Q;
import androidx.compose.ui.unit.LayoutDirection;
import java.util.List;

public final class r extends w {
    public final P d;
    public final LazyGridState e;
    public final boolean f;
    public final boolean g;
    public final int h;
    public final int i;
    public final long j;

    public r(LazyGridItemProviderImpl lazyGridItemProviderImpl0, P p0, int v, LazyGridState lazyGridState0, boolean z, boolean z1, int v1, int v2, long v3) {
        this.d = p0;
        this.e = lazyGridState0;
        this.f = z;
        this.g = z1;
        this.h = v1;
        this.i = v2;
        this.j = v3;
        super(lazyGridItemProviderImpl0, p0, v);
    }

    @Override  // androidx.compose.foundation.lazy.grid.w
    public v createItem-O3s9Psw(int v, Object object0, Object object1, int v1, int v2, List list0, long v3, int v4, int v5) {
        LayoutDirection layoutDirection0 = ((Q)this.d).getLayoutDirection();
        return new v(v, object0, this.f, v1, v2, this.g, layoutDirection0, this.h, this.i, list0, this.j, object1, this.e.getItemAnimator$foundation_release(), v3, v4, v5, null);
    }
}

