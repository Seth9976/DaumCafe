package androidx.compose.ui.graphics;

public final class c1 {
    public static final b1 Companion;
    public final int a;
    public static final int b;
    public static final int c;
    public static final int d;
    public static final int e;
    public static final int f;

    static {
        c1.Companion = new b1(null);
        c1.b = 0;
        c1.c = 1;
        c1.d = 2;
        c1.e = 3;
        c1.f = 4;
    }

    public c1(int v) {
        super();
        this.a = v;
    }

    public static final int access$getDifference$cp() {
        return c1.b;
    }

    public static final int access$getIntersect$cp() {
        return c1.c;
    }

    public static final int access$getReverseDifference$cp() {
        return c1.f;
    }

    public static final int access$getUnion$cp() {
        return c1.d;
    }

    public static final int access$getXor$cp() {
        return c1.e;
    }

    public static final c1 box-impl(int v) {
        return new c1(v);
    }

    public static int constructor-impl(int v) [...] // Inlined contents

    @Override
    public boolean equals(Object object0) {
        return c1.equals-impl(this.a, object0);
    }

    public static boolean equals-impl(int v, Object object0) {
        return object0 instanceof c1 ? v == ((c1)object0).unbox-impl() : false;
    }

    public static final boolean equals-impl0(int v, int v1) {
        return v == v1;
    }

    @Override
    public int hashCode() {
        return c1.hashCode-impl(this.a);
    }

    public static int hashCode-impl(int v) {
        return v;
    }

    @Override
    public String toString() {
        return c1.toString-impl(this.a);
    }

    public static String toString-impl(int v) {
        if(c1.equals-impl0(v, c1.b)) {
            return "Difference";
        }
        if(c1.equals-impl0(v, c1.c)) {
            return "Intersect";
        }
        if(c1.equals-impl0(v, c1.d)) {
            return "Union";
        }
        if(c1.equals-impl0(v, c1.e)) {
            return "Xor";
        }
        return c1.equals-impl0(v, c1.f) ? "ReverseDifference" : "Unknown";
    }

    public final int unbox-impl() {
        return this.a;
    }
}

