package androidx.compose.foundation.lazy.layout;

import B.e;

public final class l {
    public static final int $stable;
    public final int a;
    public final int b;

    public l(int v, int v1) {
        super();
        this.a = v;
        this.b = v1;
        if(v < 0) {
            throw new IllegalArgumentException("negative start index");
        }
        if(v1 < v) {
            throw new IllegalArgumentException("end index greater than start");
        }
    }

    public final int component1() {
        return this.a;
    }

    public final int component2() {
        return this.b;
    }

    public final l copy(int v, int v1) {
        return new l(v, v1);
    }

    public static l copy$default(l l0, int v, int v1, int v2, Object object0) {
        if((v2 & 1) != 0) {
            v = l0.a;
        }
        if((v2 & 2) != 0) {
            v1 = l0.b;
        }
        return l0.copy(v, v1);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof l)) {
            return false;
        }
        return this.a == ((l)object0).a ? this.b == ((l)object0).b : false;
    }

    public final int getEnd() {
        return this.b;
    }

    public final int getStart() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return this.b + this.a * 0x1F;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("Interval(start=");
        stringBuilder0.append(this.a);
        stringBuilder0.append(", end=");
        return e.r(stringBuilder0, this.b, ')');
    }
}

