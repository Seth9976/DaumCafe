package androidx.compose.material3;

public final class o1 {
    public static final n1 Companion;
    public final int a;
    public static final int b;

    static {
        o1.Companion = new n1(null);
        o1.b = 1;
    }

    public o1(int v) {
        super();
        this.a = v;
    }

    public static final int access$getCentered$cp() {
        return o1.b;
    }

    public static final int access$getEqualWeight$cp() [...] // Inlined contents

    public static final o1 box-impl(int v) {
        return new o1(v);
    }

    @Override
    public boolean equals(Object object0) {
        return o1.equals-impl(this.a, object0);
    }

    public static boolean equals-impl(int v, Object object0) {
        return object0 instanceof o1 ? v == ((o1)object0).unbox-impl() : false;
    }

    public static final boolean equals-impl0(int v, int v1) {
        return v == v1;
    }

    @Override
    public int hashCode() {
        return o1.hashCode-impl(this.a);
    }

    public static int hashCode-impl(int v) {
        return v;
    }

    @Override
    public String toString() {
        return o1.toString-impl(this.a);
    }

    public static String toString-impl(int v) {
        if(o1.equals-impl0(v, 0)) {
            return "EqualWeight";
        }
        return o1.equals-impl0(v, o1.b) ? "Centered" : "Unknown";
    }

    public final int unbox-impl() {
        return this.a;
    }
}

