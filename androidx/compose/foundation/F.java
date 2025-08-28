package androidx.compose.foundation;

public final class f {
    public static final e Companion;
    public final int a;
    public static final int b;
    public static final int c;

    static {
        f.Companion = new e(null);
        f.b = 1;
        f.c = 2;
    }

    public f(int v) {
        super();
        this.a = v;
    }

    public static final int access$getBehind$cp() [...] // Inlined contents

    public static final int access$getMediaOverlay$cp() {
        return f.b;
    }

    public static final int access$getOnTop$cp() {
        return f.c;
    }

    public static final f box-impl(int v) {
        return new f(v);
    }

    @Override
    public boolean equals(Object object0) {
        return f.equals-impl(this.a, object0);
    }

    public static boolean equals-impl(int v, Object object0) {
        return object0 instanceof f ? v == ((f)object0).unbox-impl() : false;
    }

    public static final boolean equals-impl0(int v, int v1) {
        return v == v1;
    }

    public final int getZOrder() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return f.hashCode-impl(this.a);
    }

    public static int hashCode-impl(int v) {
        return v;
    }

    @Override
    public String toString() {
        return f.toString-impl(this.a);
    }

    public static String toString-impl(int v) {
        return "AndroidExternalSurfaceZOrder(zOrder=" + v + ')';
    }

    public final int unbox-impl() {
        return this.a;
    }
}

