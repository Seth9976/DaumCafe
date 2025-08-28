package androidx.compose.animation;

public final class g {
    public static final f Companion;
    public final int a;
    public static final int b;
    public static final int c;
    public static final int d;
    public static final int e;
    public static final int f;
    public static final int g;

    static {
        g.Companion = new f(null);
        g.b = 0;
        g.c = 1;
        g.d = 2;
        g.e = 3;
        g.f = 4;
        g.g = 5;
    }

    public g(int v) {
        super();
        this.a = v;
    }

    public static final int access$getDown$cp() {
        return g.e;
    }

    public static final int access$getEnd$cp() {
        return g.g;
    }

    public static final int access$getLeft$cp() {
        return g.b;
    }

    public static final int access$getRight$cp() {
        return g.c;
    }

    public static final int access$getStart$cp() {
        return g.f;
    }

    public static final int access$getUp$cp() {
        return g.d;
    }

    public static final g box-impl(int v) {
        return new g(v);
    }

    public static int constructor-impl(int v) [...] // Inlined contents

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
            return "Left";
        }
        if(g.equals-impl0(v, g.c)) {
            return "Right";
        }
        if(g.equals-impl0(v, g.d)) {
            return "Up";
        }
        if(g.equals-impl0(v, g.e)) {
            return "Down";
        }
        if(g.equals-impl0(v, g.f)) {
            return "Start";
        }
        return g.equals-impl0(v, g.g) ? "End" : "Invalid";
    }

    public final int unbox-impl() {
        return this.a;
    }
}

