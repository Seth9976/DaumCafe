package cd;

import kotlin.jvm.internal.s;

public final class v {
    public static final int $stable;
    public final int a;
    public final boolean b;

    public v() {
        this(0, false, 3, null);
    }

    public v(int v, boolean z) {
        super();
        this.a = v;
        this.b = z;
    }

    public v(int v, boolean z, int v1, s s0) {
        if((v1 & 1) != 0) {
            v = 0;
        }
        if((v1 & 2) != 0) {
            z = false;
        }
        this(v, z);
    }

    public final int component1() {
        return this.a;
    }

    public final boolean component2() {
        return this.b;
    }

    public final v copy(int v, boolean z) {
        return new v(v, z);
    }

    public static v copy$default(v v0, int v1, boolean z, int v2, Object object0) {
        if((v2 & 1) != 0) {
            v1 = v0.a;
        }
        if((v2 & 2) != 0) {
            z = v0.b;
        }
        return v0.copy(v1, z);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof v)) {
            return false;
        }
        return this.a == ((v)object0).a ? this.b == ((v)object0).b : false;
    }

    public final int getCount() {
        return this.a;
    }

    public final boolean getVisible() {
        return this.b;
    }

    @Override
    public int hashCode() {
        return Boolean.hashCode(this.b) + this.a * 0x1F;
    }

    @Override
    public String toString() {
        return "RecommendFeedback(count=" + this.a + ", visible=" + this.b + ")";
    }
}

