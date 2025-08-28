package androidx.glance.appwidget.lazy;

import kotlin.jvm.internal.A;

public final class h extends i {
    public static final int $stable;
    public final int a;

    public h(int v) {
        super(null);
        this.a = v;
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        Class class0 = object0 == null ? null : object0.getClass();
        if(!A.areEqual(h.class, class0)) {
            return false;
        }
        A.checkNotNull(object0, "null cannot be cast to non-null type androidx.glance.appwidget.lazy.GridCells.Fixed");
        return this.a == ((h)object0).a;
    }

    public final int getCount() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return this.a;
    }
}

