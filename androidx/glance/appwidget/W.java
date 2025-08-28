package androidx.glance.appwidget;

import B.e;

public final class w {
    public static final int $stable;
    public final int a;

    public w(int v) {
        super();
        this.a = v;
    }

    public final int component1() {
        return this.a;
    }

    public final w copy(int v) {
        return new w(v);
    }

    public static w copy$default(w w0, int v, int v1, Object object0) {
        if((v1 & 1) != 0) {
            v = w0.a;
        }
        return w0.copy(v);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof w ? this.a == ((w)object0).a : false;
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
        return e.r(new StringBuilder("ContainerInfo(layoutId="), this.a, ')');
    }
}

