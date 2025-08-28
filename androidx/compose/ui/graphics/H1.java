package androidx.compose.ui.graphics;

public final class h1 {
    public static final g1 Companion;
    public final int a;
    public static final int b;
    public static final int c;
    public static final int d;

    static {
        h1.Companion = new g1(null);
        h1.b = 0;
        h1.c = 1;
        h1.d = 2;
    }

    public h1(int v) {
        super();
        this.a = v;
    }

    public static final int access$getLines$cp() {
        return h1.c;
    }

    public static final int access$getPoints$cp() {
        return h1.b;
    }

    public static final int access$getPolygon$cp() {
        return h1.d;
    }

    public static final h1 box-impl(int v) {
        return new h1(v);
    }

    public static int constructor-impl(int v) [...] // Inlined contents

    @Override
    public boolean equals(Object object0) {
        return h1.equals-impl(this.a, object0);
    }

    public static boolean equals-impl(int v, Object object0) {
        return object0 instanceof h1 ? v == ((h1)object0).unbox-impl() : false;
    }

    public static final boolean equals-impl0(int v, int v1) {
        return v == v1;
    }

    @Override
    public int hashCode() {
        return h1.hashCode-impl(this.a);
    }

    public static int hashCode-impl(int v) {
        return v;
    }

    @Override
    public String toString() {
        return h1.toString-impl(this.a);
    }

    public static String toString-impl(int v) {
        if(h1.equals-impl0(v, h1.b)) {
            return "Points";
        }
        if(h1.equals-impl0(v, h1.c)) {
            return "Lines";
        }
        return h1.equals-impl0(v, h1.d) ? "Polygon" : "Unknown";
    }

    public final int unbox-impl() {
        return this.a;
    }
}

