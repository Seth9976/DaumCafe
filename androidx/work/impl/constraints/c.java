package androidx.work.impl.constraints;

import B.e;

public final class c extends d {
    public final int a;

    public c(int v) {
        super(null);
        this.a = v;
    }

    public final int component1() {
        return this.a;
    }

    public final c copy(int v) {
        return new c(v);
    }

    public static c copy$default(c c0, int v, int v1, Object object0) {
        if((v1 & 1) != 0) {
            v = c0.a;
        }
        return c0.copy(v);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof c ? this.a == ((c)object0).a : false;
    }

    public final int getReason() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return this.a;
    }

    @Override
    public String toString() {
        return e.r(new StringBuilder("ConstraintsNotMet(reason="), this.a, ')');
    }
}

