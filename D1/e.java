package d1;

public final class e implements a {
    public static final int $stable;
    public final int a;

    public e(int v) {
        super();
        this.a = v;
    }

    public final int component1() {
        return this.a;
    }

    public final e copy(int v) {
        return new e(v);
    }

    public static e copy$default(e e0, int v, int v1, Object object0) {
        if((v1 & 1) != 0) {
            v = e0.a;
        }
        return e0.copy(v);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof e ? this.a == ((e)object0).a : false;
    }

    public final int getResId() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return this.a;
    }

    @Override
    public String toString() {
        return B.e.r(new StringBuilder("ResourceCheckableColorProvider(resId="), this.a, ')');
    }
}

