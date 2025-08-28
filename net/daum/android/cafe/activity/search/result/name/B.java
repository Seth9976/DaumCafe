package net.daum.android.cafe.activity.search.result.name;

public final class b {
    public static final int $stable;
    public static final a Companion;
    public final boolean a;
    public final boolean b;

    static {
        b.Companion = new a(null);
    }

    public b(boolean z, boolean z1) {
        super();
        this.a = z;
        this.b = z1;
    }

    public final boolean component1() {
        return this.a;
    }

    public final boolean component2() {
        return this.b;
    }

    public final b copy(boolean z, boolean z1) {
        return new b(z, z1);
    }

    public static b copy$default(b b0, boolean z, boolean z1, int v, Object object0) {
        if((v & 1) != 0) {
            z = b0.a;
        }
        if((v & 2) != 0) {
            z1 = b0.b;
        }
        return b0.copy(z, z1);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof b)) {
            return false;
        }
        return this.a == ((b)object0).a ? this.b == ((b)object0).b : false;
    }

    @Override
    public int hashCode() {
        return Boolean.hashCode(this.b) + Boolean.hashCode(this.a) * 0x1F;
    }

    public final boolean isManage() {
        return this.b;
    }

    public final boolean isStarjoin() {
        return this.a;
    }

    @Override
    public String toString() {
        return "FanCafeSupport(isStarjoin=" + this.a + ", isManage=" + this.b + ")";
    }
}

