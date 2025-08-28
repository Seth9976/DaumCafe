package androidx.compose.ui.graphics;

public final class n0 {
    public static final m0 Companion;
    public final int a;
    public static final int b;
    public static final int c;
    public static final int d;

    static {
        n0.Companion = new m0(null);
        n0.b = 0;
        n0.c = 1;
        n0.d = 2;
    }

    public n0(int v) {
        super();
        this.a = v;
    }

    public static final int access$getAuto$cp() {
        return n0.b;
    }

    public static final int access$getModulateAlpha$cp() {
        return n0.d;
    }

    public static final int access$getOffscreen$cp() {
        return n0.c;
    }

    public static final n0 box-impl(int v) {
        return new n0(v);
    }

    public static int constructor-impl(int v) [...] // Inlined contents

    @Override
    public boolean equals(Object object0) {
        return n0.equals-impl(this.a, object0);
    }

    public static boolean equals-impl(int v, Object object0) {
        return object0 instanceof n0 ? v == ((n0)object0).unbox-impl() : false;
    }

    public static final boolean equals-impl0(int v, int v1) {
        return v == v1;
    }

    @Override
    public int hashCode() {
        return n0.hashCode-impl(this.a);
    }

    public static int hashCode-impl(int v) {
        return v;
    }

    @Override
    public String toString() {
        return n0.toString-impl(this.a);
    }

    public static String toString-impl(int v) {
        return "CompositingStrategy(value=" + v + ')';
    }

    public final int unbox-impl() {
        return this.a;
    }
}

