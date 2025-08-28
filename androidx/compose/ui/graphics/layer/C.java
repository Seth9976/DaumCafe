package androidx.compose.ui.graphics.layer;

public final class c {
    public static final b Companion;
    public final int a;
    public static final int b;
    public static final int c;
    public static final int d;

    static {
        c.Companion = new b(null);
        c.b = 0;
        c.c = 1;
        c.d = 2;
    }

    public c(int v) {
        super();
        this.a = v;
    }

    public static final int access$getAuto$cp() {
        return c.b;
    }

    public static final int access$getModulateAlpha$cp() {
        return c.d;
    }

    public static final int access$getOffscreen$cp() {
        return c.c;
    }

    public static final c box-impl(int v) {
        return new c(v);
    }

    public static int constructor-impl(int v) [...] // Inlined contents

    @Override
    public boolean equals(Object object0) {
        return c.equals-impl(this.a, object0);
    }

    public static boolean equals-impl(int v, Object object0) {
        return object0 instanceof c ? v == ((c)object0).unbox-impl() : false;
    }

    public static final boolean equals-impl0(int v, int v1) {
        return v == v1;
    }

    @Override
    public int hashCode() {
        return c.hashCode-impl(this.a);
    }

    public static int hashCode-impl(int v) {
        return v;
    }

    @Override
    public String toString() {
        return c.toString-impl(this.a);
    }

    public static String toString-impl(int v) {
        return "CompositingStrategy(value=" + v + ')';
    }

    public final int unbox-impl() {
        return this.a;
    }
}

