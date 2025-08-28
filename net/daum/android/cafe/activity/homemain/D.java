package net.daum.android.cafe.activity.homemain;

import B.e;

public final class d extends f {
    public static final int $stable;
    public final int a;

    public d(int v) {
        super(null);
        this.a = v;
    }

    public final int component1() {
        return this.a;
    }

    public final d copy(int v) {
        return new d(v);
    }

    public static d copy$default(d d0, int v, int v1, Object object0) {
        if((v1 & 1) != 0) {
            v = d0.a;
        }
        return d0.copy(v);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof d ? this.a == ((d)object0).a : false;
    }

    public final int getLockMode() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return this.a;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("SetOcafeDrawerLockMode(lockMode=");
        return e.l(this.a, ")", stringBuilder0);
    }
}

