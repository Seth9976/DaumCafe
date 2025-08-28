package Yb;

import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class e extends f {
    public final g b;

    public e() {
        this(null, 1, null);
    }

    public e(g g0) {
        super(g0, null);
        this.b = g0;
    }

    public e(g g0, int v, s s0) {
        if((v & 1) != 0) {
            g0 = null;
        }
        this(g0);
    }

    public final g component1() {
        return this.b;
    }

    public final e copy(g g0) {
        return new e(g0);
    }

    public static e copy$default(e e0, g g0, int v, Object object0) {
        if((v & 1) != 0) {
            g0 = e0.b;
        }
        return e0.copy(g0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof e ? A.areEqual(this.b, ((e)object0).b) : false;
    }

    @Override  // Yb.f
    public g getData() {
        return this.b;
    }

    @Override
    public int hashCode() {
        return this.b == null ? 0 : this.b.hashCode();
    }

    @Override
    public String toString() {
        return "Loading(data=" + this.b + ")";
    }
}

