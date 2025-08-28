package kotlin;

import kotlin.jvm.internal.A;

public final class j implements Comparable {
    public static final j CURRENT = null;
    public static final i Companion = null;
    public static final int MAX_COMPONENT_VALUE = 0xFF;
    public final int b;
    public final int c;
    public final int d;
    public final int e;

    static {
        j.Companion = new i(null);
        j.CURRENT = k.get();
    }

    public j(int v, int v1) {
        this(v, v1, 0);
    }

    public j(int v, int v1, int v2) {
        super();
        this.b = v;
        this.c = v1;
        this.d = v2;
        if(v < 0 || v >= 0x100 || v1 < 0 || v1 >= 0x100 || v2 < 0 || v2 >= 0x100) {
            throw new IllegalArgumentException(("Version components are out of range: " + v + '.' + v1 + '.' + v2).toString());
        }
        this.e = (v << 16) + (v1 << 8) + v2;
    }

    @Override
    public int compareTo(Object object0) {
        return this.compareTo(((j)object0));
    }

    public int compareTo(j j0) {
        A.checkNotNullParameter(j0, "other");
        return this.e - j0.e;
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        j j0 = object0 instanceof j ? ((j)object0) : null;
        return j0 == null ? false : this.e == j0.e;
    }

    public final int getMajor() {
        return this.b;
    }

    public final int getMinor() {
        return this.c;
    }

    public final int getPatch() {
        return this.d;
    }

    @Override
    public int hashCode() {
        return this.e;
    }

    public final boolean isAtLeast(int v, int v1) {
        return this.b > v || this.b == v && this.c >= v1;
    }

    // 去混淆评级： 低(20)
    public final boolean isAtLeast(int v, int v1, int v2) {
        return this.b > v || this.b == v && (this.c > v1 || this.c == v1 && this.d >= v2);
    }

    @Override
    public String toString() {
        return this.b + '.' + this.c + '.' + this.d;
    }
}

