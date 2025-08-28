package La;

public final class h extends j {
    public static final int $stable;
    public final int a;
    public final boolean b;

    public h(int v, boolean z) {
        super(null);
        this.a = v;
        this.b = z;
    }

    public final int component1() {
        return this.a;
    }

    public final boolean component2() {
        return this.b;
    }

    public final h copy(int v, boolean z) {
        return new h(v, z);
    }

    public static h copy$default(h h0, int v, boolean z, int v1, Object object0) {
        if((v1 & 1) != 0) {
            v = h0.a;
        }
        if((v1 & 2) != 0) {
            z = h0.b;
        }
        return h0.copy(v, z);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof h)) {
            return false;
        }
        return this.a == ((h)object0).a ? this.b == ((h)object0).b : false;
    }

    public final int getTabCount() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return Boolean.hashCode(this.b) + this.a * 0x1F;
    }

    public final boolean isFriendAndBlockTabVisible() {
        return this.b;
    }

    @Override
    public String toString() {
        return "UpdateBlockTabCount(tabCount=" + this.a + ", isFriendAndBlockTabVisible=" + this.b + ")";
    }
}

