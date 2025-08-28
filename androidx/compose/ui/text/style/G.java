package androidx.compose.ui.text.style;

public final class g {
    public static final f Companion;
    public final int a;
    public static final int b;
    public static final int c;
    public static final int d;

    static {
        g.Companion = new f(null);
        g.b = 1;
        g.c = 2;
        g.d = 0x80000000;
    }

    public g(int v) {
        super();
        this.a = v;
    }

    public static final int access$getAuto$cp() {
        return g.c;
    }

    public static final int access$getNone$cp() {
        return g.b;
    }

    public static final int access$getUnspecified$cp() {
        return g.d;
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
        if(g.equals-impl0(v, g.b)) {
            return "Hyphens.None";
        }
        if(g.equals-impl0(v, g.c)) {
            return "Hyphens.Auto";
        }
        return g.equals-impl0(v, g.d) ? "Hyphens.Unspecified" : "Invalid";
    }

    public final int unbox-impl() {
        return this.a;
    }
}

