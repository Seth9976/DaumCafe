package androidx.compose.foundation.lazy.grid;

import g0.e;
import g0.j;
import java.util.List;
import kotlin.jvm.internal.s;

public final class b implements d {
    public static final int $stable;
    public final float a;

    public b(float f, s s0) {
        super();
        this.a = f;
        if(j.compareTo-0680j_4(f, 0.0f) <= 0) {
            throw new IllegalArgumentException(("Provided min size " + j.toString-impl(f) + " should be larger than zero.").toString());
        }
    }

    @Override  // androidx.compose.foundation.lazy.grid.d
    public List calculateCrossAxisCellSizes(e e0, int v, int v1) {
        return LazyGridDslKt.access$calculateCellsCrossAxisSizeImpl(v, Math.max((v + v1) / (e0.roundToPx-0680j_4(this.a) + v1), 1), v1);
    }

    // 去混淆评级： 低(20)
    @Override
    public boolean equals(Object object0) {
        return object0 instanceof b && j.equals-impl0(this.a, ((b)object0).a);
    }

    @Override
    public int hashCode() {
        return j.hashCode-impl(this.a);
    }
}

