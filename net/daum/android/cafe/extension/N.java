package net.daum.android.cafe.extension;

import B.e;

public final class n {
    public static final int $stable;
    public final int a;
    public final int b;

    public n(int v, int v1) {
        super();
        this.a = v;
        this.b = v1;
    }

    public final int component1() {
        return this.a;
    }

    public final int component2() {
        return this.b;
    }

    public final n copy(int v, int v1) {
        return new n(v, v1);
    }

    public static n copy$default(n n0, int v, int v1, int v2, Object object0) {
        if((v2 & 1) != 0) {
            v = n0.a;
        }
        if((v2 & 2) != 0) {
            v1 = n0.b;
        }
        return n0.copy(v, v1);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof n)) {
            return false;
        }
        return this.a == ((n)object0).a ? this.b == ((n)object0).b : false;
    }

    public final int getDay() {
        return this.a;
    }

    public final int getHour() {
        return this.b;
    }

    @Override
    public int hashCode() {
        return this.b + this.a * 0x1F;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("DayHour(day=");
        stringBuilder0.append(this.a);
        stringBuilder0.append(", hour=");
        return e.l(this.b, ")", stringBuilder0);
    }
}

