package androidx.compose.foundation;

import W7.d;
import g0.e;

public final class k implements f0 {
    public final int a;
    public final float b;

    public k(float f, int v) {
        this.a = v;
        this.b = f;
        super();
    }

    @Override  // androidx.compose.foundation.f0
    public final int calculateSpacing(e e0, int v, int v1) {
        return this.a == 0 ? e0.roundToPx-0680j_4(this.b) : d.roundToInt(this.b * ((float)v1));
    }
}

