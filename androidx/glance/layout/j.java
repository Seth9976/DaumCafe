package androidx.glance.layout;

public final class j {
    public static final i Companion;
    public final int a;
    public static final int b;
    public static final int c;
    public static final int d;

    static {
        j.Companion = new i(null);
        j.b = 0;
        j.c = 1;
        j.d = 2;
    }

    public j(int v) {
        super();
        this.a = v;
    }

    public static final int access$getCrop$cp() {
        return j.b;
    }

    public static final int access$getFillBounds$cp() {
        return j.d;
    }

    public static final int access$getFit$cp() {
        return j.c;
    }

    public static final j box-impl(int v) {
        return new j(v);
    }

    public static int constructor-impl(int v) [...] // Inlined contents

    @Override
    public boolean equals(Object object0) {
        return j.equals-impl(this.a, object0);
    }

    public static boolean equals-impl(int v, Object object0) {
        return object0 instanceof j ? v == ((j)object0).unbox-impl() : false;
    }

    public static final boolean equals-impl0(int v, int v1) {
        return v == v1;
    }

    @Override
    public int hashCode() {
        return j.hashCode-impl(this.a);
    }

    public static int hashCode-impl(int v) {
        return v;
    }

    @Override
    public String toString() {
        return j.toString-impl(this.a);
    }

    public static String toString-impl(int v) {
        return "ContentScale(value=" + v + ')';
    }

    public final int unbox-impl() {
        return this.a;
    }
}

