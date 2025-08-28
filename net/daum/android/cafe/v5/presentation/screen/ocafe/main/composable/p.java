package net.daum.android.cafe.v5.presentation.screen.ocafe.main.composable;

import B.e;

public final class p implements x {
    public static final int $stable;
    public final long a;

    public p(long v) {
        super();
        this.a = v;
    }

    public final long component1() {
        return this.a;
    }

    public final p copy(long v) {
        return new p(v);
    }

    public static p copy$default(p p0, long v, int v1, Object object0) {
        if((v1 & 1) != 0) {
            v = p0.a;
        }
        return p0.copy(v);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof p ? this.a == ((p)object0).a : false;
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
        StringBuilder stringBuilder0 = new StringBuilder("PopularTable(tableId=");
        return e.n(this.a, ")", stringBuilder0);
    }
}

