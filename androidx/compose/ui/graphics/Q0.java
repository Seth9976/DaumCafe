package androidx.compose.ui.graphics;

public final class q0 {
    public static final p0 Companion;
    public final int a;
    public static final int b;
    public static final int c;
    public static final int d;
    public static final int e;

    static {
        q0.Companion = new p0(null);
        q0.b = 0;
        q0.c = 1;
        q0.d = 2;
        q0.e = 3;
    }

    public q0(int v) {
        super();
        this.a = v;
    }

    public static final int access$getHigh$cp() {
        return q0.e;
    }

    public static final int access$getLow$cp() {
        return q0.c;
    }

    public static final int access$getMedium$cp() {
        return q0.d;
    }

    public static final int access$getNone$cp() {
        return q0.b;
    }

    public static final q0 box-impl(int v) {
        return new q0(v);
    }

    public static int constructor-impl(int v) [...] // Inlined contents

    @Override
    public boolean equals(Object object0) {
        return q0.equals-impl(this.a, object0);
    }

    public static boolean equals-impl(int v, Object object0) {
        return object0 instanceof q0 ? v == ((q0)object0).unbox-impl() : false;
    }

    public static final boolean equals-impl0(int v, int v1) {
        return v == v1;
    }

    public final int getValue() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return q0.hashCode-impl(this.a);
    }

    public static int hashCode-impl(int v) {
        return v;
    }

    @Override
    public String toString() {
        return q0.toString-impl(this.a);
    }

    public static String toString-impl(int v) {
        if(q0.equals-impl0(v, q0.b)) {
            return "None";
        }
        if(q0.equals-impl0(v, q0.c)) {
            return "Low";
        }
        if(q0.equals-impl0(v, q0.d)) {
            return "Medium";
        }
        return q0.equals-impl0(v, q0.e) ? "High" : "Unknown";
    }

    public final int unbox-impl() {
        return this.a;
    }
}

