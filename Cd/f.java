package cd;

import B.e;

public final class f implements l {
    public static final int $stable;
    public final long a;

    public f(long v) {
        super();
        this.a = v;
    }

    public final long component1() {
        return this.a;
    }

    public final f copy(long v) {
        return new f(v);
    }

    public static f copy$default(f f0, long v, int v1, Object object0) {
        if((v1 & 1) != 0) {
            v = f0.a;
        }
        return f0.copy(v);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof f ? this.a == ((f)object0).a : false;
    }

    @Override  // cd.l
    public String getContentType() {
        return l.super.getContentType();
    }

    public final long getId() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return Long.hashCode(this.a);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("NativeAdPlaceholder(id=");
        return e.n(this.a, ")", stringBuilder0);
    }
}

