package androidx.glance.text;

public final class g {
    public static final f Companion;
    public final int a;
    public static final int b;
    public static final int c;
    public static final int d;

    static {
        g.Companion = new f(null);
        g.b = 400;
        g.c = 500;
        g.d = 700;
    }

    public g(int v) {
        super();
        this.a = v;
    }

    public static final int access$getBold$cp() {
        return g.d;
    }

    public static final int access$getMedium$cp() {
        return g.c;
    }

    public static final int access$getNormal$cp() {
        return g.b;
    }

    public static final g box-impl(int v) {
        return new g(v);
    }

    @Override
    public boolean equals(Object object0) {
        return g.equals-impl(this.a, object0);
    }

    public static boolean equals-impl(int v, Object object0) {
        return object0 instanceof g ? v == ((g)object0).unbox-impl() : false;
    }

    public static final boolean equals-impl0(int v, int v1) {
        return v == v1;
    }

    public final int getValue() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return g.hashCode-impl(this.a);
    }

    public static int hashCode-impl(int v) {
        return v;
    }

    @Override
    public String toString() {
        return g.toString-impl(this.a);
    }

    public static String toString-impl(int v) {
        return "FontWeight(value=" + v + ')';
    }

    public final int unbox-impl() {
        return this.a;
    }
}

