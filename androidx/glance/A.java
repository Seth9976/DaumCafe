package androidx.glance;

import B.e;

public final class a implements B {
    public static final int $stable;
    public final int a;

    public a(int v) {
        super();
        this.a = v;
    }

    public final int getResId() {
        return this.a;
    }

    @Override
    public String toString() {
        return e.r(new StringBuilder("AndroidResourceImageProvider(resId="), this.a, ')');
    }
}

