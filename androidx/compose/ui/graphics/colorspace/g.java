package androidx.compose.ui.graphics.colorspace;

public final class g {
    public static final f Companion;
    public final long a;
    public static final long b;
    public static final long c;
    public static final long d;
    public static final long e;

    static {
        g.Companion = new f(null);
        g.b = 0x300000000L;
        g.c = 0x300000001L;
        g.d = 0x300000002L;
        g.e = 0x400000003L;
    }

    public g(long v) {
        super();
        this.a = v;
    }

    public static final long access$getCmyk$cp() {
        return g.e;
    }

    public static final long access$getLab$cp() {
        return g.d;
    }

    public static final long access$getRgb$cp() {
        return g.b;
    }

    public static final long access$getXyz$cp() {
        return g.c;
    }

    public static final g box-impl(long v) {
        return new g(v);
    }

    public static long constructor-impl(long v) [...] // Inlined contents

    @Override
    public boolean equals(Object object0) {
        return g.equals-impl(this.a, object0);
    }

    public static boolean equals-impl(long v, Object object0) {
        return object0 instanceof g ? v == ((g)object0).unbox-impl() : false;
    }

    public static final boolean equals-impl0(long v, long v1) {
        return v == v1;
    }

    public static void getComponentCount$annotations() {
    }

    public static final int getComponentCount-impl(long v) {
        return (int)(v >> 0x20);
    }

    @Override
    public int hashCode() {
        return g.hashCode-impl(this.a);
    }

    public static int hashCode-impl(long v) {
        return Long.hashCode(v);
    }

    @Override
    public String toString() {
        return g.toString-impl(this.a);
    }

    public static String toString-impl(long v) {
        if(g.equals-impl0(v, g.b)) {
            return "Rgb";
        }
        if(g.equals-impl0(v, g.c)) {
            return "Xyz";
        }
        if(g.equals-impl0(v, g.d)) {
            return "Lab";
        }
        return g.equals-impl0(v, g.e) ? "Cmyk" : "Unknown";
    }

    public final long unbox-impl() {
        return this.a;
    }
}

