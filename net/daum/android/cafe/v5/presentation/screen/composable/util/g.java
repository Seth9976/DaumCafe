package net.daum.android.cafe.v5.presentation.screen.composable.util;

import B.e;

public final class g extends k {
    public static final int $stable;
    public final long a;

    public g(long v) {
        super(null);
        this.a = v;
    }

    public final long component1() {
        return this.a;
    }

    public final g copy(long v) {
        return new g(v);
    }

    public static g copy$default(g g0, long v, int v1, Object object0) {
        if((v1 & 1) != 0) {
            v = g0.a;
        }
        return g0.copy(v);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof g ? this.a == ((g)object0).a : false;
    }

    public final long getTableId() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return Long.hashCode(this.a);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("Table(tableId=");
        return e.n(this.a, ")", stringBuilder0);
    }
}

