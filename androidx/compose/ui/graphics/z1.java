package androidx.compose.ui.graphics;

public final class z1 {
    public static final y1 Companion;
    public final int a;
    public static final int b;
    public static final int c;
    public static final int d;

    static {
        z1.Companion = new y1(null);
        z1.b = 0;
        z1.c = 1;
        z1.d = 2;
    }

    public z1(int v) {
        super();
        this.a = v;
    }

    public static final int access$getMorph$cp() {
        return z1.d;
    }

    public static final int access$getRotate$cp() {
        return z1.c;
    }

    public static final int access$getTranslate$cp() {
        return z1.b;
    }

    public static final z1 box-impl(int v) {
        return new z1(v);
    }

    public static int constructor-impl(int v) [...] // Inlined contents

    @Override
    public boolean equals(Object object0) {
        return z1.equals-impl(this.a, object0);
    }

    public static boolean equals-impl(int v, Object object0) {
        return object0 instanceof z1 ? v == ((z1)object0).unbox-impl() : false;
    }

    public static final boolean equals-impl0(int v, int v1) {
        return v == v1;
    }

    @Override
    public int hashCode() {
        return z1.hashCode-impl(this.a);
    }

    public static int hashCode-impl(int v) {
        return v;
    }

    @Override
    public String toString() {
        return z1.toString-impl(this.a);
    }

    public static String toString-impl(int v) {
        if(z1.equals-impl0(v, z1.b)) {
            return "Translate";
        }
        if(z1.equals-impl0(v, z1.c)) {
            return "Rotate";
        }
        return z1.equals-impl0(v, z1.d) ? "Morph" : "Unknown";
    }

    public final int unbox-impl() {
        return this.a;
    }
}

