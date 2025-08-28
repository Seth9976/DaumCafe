package net.daum.android.cafe.extension;

import B.e;

public final class w {
    public static final int $stable;
    public final int a;
    public final int b;

    public w(int v, int v1) {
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

    public final w copy(int v, int v1) {
        return new w(v, v1);
    }

    public static w copy$default(w w0, int v, int v1, int v2, Object object0) {
        if((v2 & 1) != 0) {
            v = w0.a;
        }
        if((v2 & 2) != 0) {
            v1 = w0.b;
        }
        return w0.copy(v, v1);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof w)) {
            return false;
        }
        return this.a == ((w)object0).a ? this.b == ((w)object0).b : false;
    }

    public final int getHour() {
        return this.a;
    }

    public final int getMin() {
        return this.b;
    }

    @Override
    public int hashCode() {
        return this.b + this.a * 0x1F;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("HourMin(hour=");
        stringBuilder0.append(this.a);
        stringBuilder0.append(", min=");
        return e.l(this.b, ")", stringBuilder0);
    }
}

