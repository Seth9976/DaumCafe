package androidx.compose.foundation.lazy.grid;

import g0.e;
import java.util.List;

public final class c implements d {
    public static final int $stable;
    public final int a;

    public c(int v) {
        super();
        this.a = v;
        if(v <= 0) {
            throw new IllegalArgumentException(("Provided count " + v + " should be larger than zero").toString());
        }
    }

    @Override  // androidx.compose.foundation.lazy.grid.d
    public List calculateCrossAxisCellSizes(e e0, int v, int v1) {
        return LazyGridDslKt.access$calculateCellsCrossAxisSizeImpl(v, this.a, v1);
    }

    @Override
    public boolean equals(Object object0) {
        return object0 instanceof c && this.a == ((c)object0).a;
    }

    @Override
    public int hashCode() {
        return -this.a;
    }
}

