package androidx.glance.appwidget.lazy;

import g0.j;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class g extends i {
    public static final int $stable;
    public final float a;

    public g(float f, s s0) {
        super(null);
        this.a = f;
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        Class class0 = object0 == null ? null : object0.getClass();
        if(!A.areEqual(g.class, class0)) {
            return false;
        }
        A.checkNotNull(object0, "null cannot be cast to non-null type androidx.glance.appwidget.lazy.GridCells.Adaptive");
        return j.equals-impl0(this.a, ((g)object0).a);
    }

    public final float getMinSize-D9Ej5fM() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return j.hashCode-impl(this.a);
    }
}

