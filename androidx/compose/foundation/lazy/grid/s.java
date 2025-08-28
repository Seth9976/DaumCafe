package androidx.compose.foundation.lazy.grid;

import java.util.List;

public final class s extends y {
    public final boolean g;
    public final D h;

    public s(boolean z, D d0, int v, int v1, r r0, LazyGridSpanLayoutProvider lazyGridSpanLayoutProvider0) {
        this.g = z;
        this.h = d0;
        super(z, d0, v, v1, r0, lazyGridSpanLayoutProvider0);
    }

    @Override  // androidx.compose.foundation.lazy.grid.y
    public x createLine(int v, v[] arr_v, List list0, int v1) {
        return new x(v, arr_v, this.h, list0, this.g, v1);
    }
}

