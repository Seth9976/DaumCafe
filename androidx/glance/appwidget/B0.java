package androidx.glance.appwidget;

import B.e;

public final class b0 {
    public static final int $stable;
    public final int a;

    public b0(int v) {
        super();
        this.a = v;
    }

    public final int component1() {
        return this.a;
    }

    public final b0 copy(int v) {
        return new b0(v);
    }

    public static b0 copy$default(b0 b00, int v, int v1, Object object0) {
        if((v1 & 1) != 0) {
            v = b00.a;
        }
        return b00.copy(v);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof b0 ? this.a == ((b0)object0).a : false;
    }

    public final int getLayoutId() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return this.a;
    }

    @Override
    public String toString() {
        return e.r(new StringBuilder("LayoutInfo(layoutId="), this.a, ')');
    }
}

