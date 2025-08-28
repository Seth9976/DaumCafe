package Mc;

import B.e;

public final class a extends c {
    public static final int $stable;
    public final long b;

    public a(long v) {
        super(v, null);
        this.b = v;
    }

    public final long component1() {
        return this.b;
    }

    public final a copy(long v) {
        return new a(v);
    }

    public static a copy$default(a a0, long v, int v1, Object object0) {
        if((v1 & 1) != 0) {
            v = a0.b;
        }
        return a0.copy(v);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof a ? this.b == ((a)object0).b : false;
    }

    @Override  // Mc.c
    public long getTableId() {
        return this.b;
    }

    @Override
    public int hashCode() {
        return Long.hashCode(this.b);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("Closed(tableId=");
        return e.n(this.b, ")", stringBuilder0);
    }
}

