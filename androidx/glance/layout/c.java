package androidx.glance.layout;

public final class c {
    public static final b Companion;
    public final int a;
    public static final int b;
    public static final int c;

    static {
        c.Companion = new b(null);
        c.b = 1;
        c.c = 2;
    }

    public c(int v) {
        super();
        this.a = v;
    }

    public static final int access$getCenterHorizontally$cp() {
        return c.b;
    }

    public static final int access$getEnd$cp() {
        return c.c;
    }

    public static final int access$getStart$cp() [...] // Inlined contents

    public static final c box-impl(int v) {
        return new c(v);
    }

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
        return "Horizontal(value=" + v + ')';
    }

    public final int unbox-impl() {
        return this.a;
    }
}

