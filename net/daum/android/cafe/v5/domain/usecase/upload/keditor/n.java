package net.daum.android.cafe.v5.domain.usecase.upload.keditor;

import B.e;

public final class n extends o {
    public static final int $stable;
    public final long a;

    public n(long v) {
        super(null);
        this.a = v;
    }

    public final long component1() {
        return this.a;
    }

    public final n copy(long v) {
        return new n(v);
    }

    public static n copy$default(n n0, long v, int v1, Object object0) {
        if((v1 & 1) != 0) {
            v = n0.a;
        }
        return n0.copy(v);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof n ? this.a == ((n)object0).a : false;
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
        StringBuilder stringBuilder0 = new StringBuilder("Otable(tableId=");
        return e.n(this.a, ")", stringBuilder0);
    }
}

