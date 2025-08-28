package androidx.compose.foundation;

public final class b0 {
    public static final a0 Companion;
    public final int a;
    public static final int b;

    static {
        b0.Companion = new a0(null);
        b0.b = 1;
    }

    public b0(int v) {
        super();
        this.a = v;
    }

    public static final int access$getImmediately$cp() [...] // Inlined contents

    public static final int access$getWhileFocused$cp() {
        return b0.b;
    }

    public static final b0 box-impl(int v) {
        return new b0(v);
    }

    @Override
    public boolean equals(Object object0) {
        return b0.equals-impl(this.a, object0);
    }

    public static boolean equals-impl(int v, Object object0) {
        return object0 instanceof b0 ? v == ((b0)object0).unbox-impl() : false;
    }

    public static final boolean equals-impl0(int v, int v1) {
        return v == v1;
    }

    @Override
    public int hashCode() {
        return b0.hashCode-impl(this.a);
    }

    public static int hashCode-impl(int v) {
        return v;
    }

    @Override
    public String toString() {
        return b0.toString-impl(this.a);
    }

    public static String toString-impl(int v) {
        if(b0.equals-impl0(v, 0)) {
            return "Immediately";
        }
        if(!b0.equals-impl0(v, b0.b)) {
            throw new IllegalStateException(("invalid value: " + v).toString());
        }
        return "WhileFocused";
    }

    public final int unbox-impl() {
        return this.a;
    }
}

