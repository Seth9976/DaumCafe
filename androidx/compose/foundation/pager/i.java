package androidx.compose.foundation.pager;

import g0.e;
import kotlin.jvm.internal.s;

public final class i implements j {
    public static final int $stable;
    public final float a;

    public i(float f, s s0) {
        super();
        this.a = f;
    }

    @Override  // androidx.compose.foundation.pager.j
    public int calculateMainAxisPageSize(e e0, int v, int v1) {
        return e0.roundToPx-0680j_4(this.a);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof i ? g0.j.equals-impl0(this.a, ((i)object0).a) : false;
    }

    public final float getPageSize-D9Ej5fM() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return g0.j.hashCode-impl(this.a);
    }
}

