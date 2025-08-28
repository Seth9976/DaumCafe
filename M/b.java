package M;

import B.e;
import kotlin.jvm.internal.s;

public final class b {
    public static final int $stable = 8;
    public int a;

    public b() {
        this(0, 1, null);
    }

    public b(int v) {
        super();
        this.a = v;
    }

    public b(int v, int v1, s s0) {
        if((v1 & 1) != 0) {
            v = 0;
        }
        this(v);
    }

    public final int component1() {
        return this.a;
    }

    public final b copy(int v) {
        return new b(v);
    }

    public static b copy$default(b b0, int v, int v1, Object object0) {
        if((v1 & 1) != 0) {
            v = b0.a;
        }
        return b0.copy(v);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof b ? this.a == ((b)object0).a : false;
    }

    public final int getCount() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return this.a;
    }

    public final void plusAssign(int v) {
        this.a += v;
    }

    public final void setCount(int v) {
        this.a = v;
    }

    @Override
    public String toString() {
        return e.r(new StringBuilder("DeltaCounter(count="), this.a, ')');
    }
}

