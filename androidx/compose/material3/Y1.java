package androidx.compose.material3;

public final class y1 {
    public static final x1 Companion;
    public final int a;
    public static final int b;

    static {
        y1.Companion = new x1(null);
        y1.b = 1;
    }

    public y1(int v) {
        super();
        this.a = v;
    }

    public static final int access$getStart$cp() {
        return y1.b;
    }

    public static final int access$getTop$cp() [...] // Inlined contents

    public static final y1 box-impl(int v) {
        return new y1(v);
    }

    @Override
    public boolean equals(Object object0) {
        return y1.equals-impl(this.a, object0);
    }

    public static boolean equals-impl(int v, Object object0) {
        return object0 instanceof y1 ? v == ((y1)object0).unbox-impl() : false;
    }

    public static final boolean equals-impl0(int v, int v1) {
        return v == v1;
    }

    @Override
    public int hashCode() {
        return y1.hashCode-impl(this.a);
    }

    public static int hashCode-impl(int v) {
        return v;
    }

    @Override
    public String toString() {
        return y1.toString-impl(this.a);
    }

    public static String toString-impl(int v) {
        if(y1.equals-impl0(v, 0)) {
            return "Top";
        }
        return y1.equals-impl0(v, y1.b) ? "Start" : "Unknown";
    }

    public final int unbox-impl() {
        return this.a;
    }
}

