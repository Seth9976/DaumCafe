package La;

public final class i extends j {
    public static final int $stable;
    public final int a;
    public final boolean b;

    public i(int v, boolean z) {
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

    public final i copy(int v, boolean z) {
        return new i(v, z);
    }

    public static i copy$default(i i0, int v, boolean z, int v1, Object object0) {
        if((v1 & 1) != 0) {
            v = i0.a;
        }
        if((v1 & 2) != 0) {
            z = i0.b;
        }
        return i0.copy(v, z);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof i)) {
            return false;
        }
        return this.a == ((i)object0).a ? this.b == ((i)object0).b : false;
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
        return "UpdateFriendTabCount(tabCount=" + this.a + ", isFriendAndBlockTabVisible=" + this.b + ")";
    }
}

