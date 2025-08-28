package androidx.compose.ui.graphics.colorspace;

public final class x {
    public static final w Companion;
    public final int a;
    public static final int b;
    public static final int c;
    public static final int d;
    public static final int e;

    static {
        x.Companion = new w(null);
        x.b = 0;
        x.c = 1;
        x.d = 2;
        x.e = 3;
    }

    public x(int v) {
        super();
        this.a = v;
    }

    public static final int access$getAbsolute$cp() {
        return x.e;
    }

    public static final int access$getPerceptual$cp() {
        return x.b;
    }

    public static final int access$getRelative$cp() {
        return x.c;
    }

    public static final int access$getSaturation$cp() {
        return x.d;
    }

    public static final x box-impl(int v) {
        return new x(v);
    }

    public static int constructor-impl(int v) [...] // Inlined contents

    @Override
    public boolean equals(Object object0) {
        return x.equals-impl(this.a, object0);
    }

    public static boolean equals-impl(int v, Object object0) {
        return object0 instanceof x ? v == ((x)object0).unbox-impl() : false;
    }

    public static final boolean equals-impl0(int v, int v1) {
        return v == v1;
    }

    @Override
    public int hashCode() {
        return x.hashCode-impl(this.a);
    }

    public static int hashCode-impl(int v) {
        return v;
    }

    @Override
    public String toString() {
        return x.toString-impl(this.a);
    }

    public static String toString-impl(int v) {
        if(x.equals-impl0(v, x.b)) {
            return "Perceptual";
        }
        if(x.equals-impl0(v, x.c)) {
            return "Relative";
        }
        if(x.equals-impl0(v, x.d)) {
            return "Saturation";
        }
        return x.equals-impl0(v, x.e) ? "Absolute" : "Unknown";
    }

    public final int unbox-impl() {
        return this.a;
    }
}

