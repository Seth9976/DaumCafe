package androidx.compose.ui.text.style;

public final class r {
    public static final q Companion;
    public final float a;
    public static final float b;
    public static final float c;
    public static final float d;
    public static final float e;

    static {
        r.Companion = new q(null);
        r.b = 0.0f;
        r.c = 0.5f;
        r.d = -1.0f;
        r.e = 1.0f;
    }

    public r(float f) {
        super();
        this.a = f;
    }

    public static final float access$getBottom$cp() {
        return r.e;
    }

    public static final float access$getCenter$cp() {
        return r.c;
    }

    public static final float access$getProportional$cp() {
        return r.d;
    }

    public static final float access$getTop$cp() {
        return r.b;
    }

    public static final r box-impl(float f) {
        return new r(f);
    }

    public static float constructor-impl(float f) [...] // Inlined contents

    @Override
    public boolean equals(Object object0) {
        return r.equals-impl(this.a, object0);
    }

    public static boolean equals-impl(float f, Object object0) {
        return object0 instanceof r ? Float.compare(f, ((r)object0).unbox-impl()) == 0 : false;
    }

    public static final boolean equals-impl0(float f, float f1) {
        return Float.compare(f, f1) == 0;
    }

    @Override
    public int hashCode() {
        return r.hashCode-impl(this.a);
    }

    public static int hashCode-impl(float f) {
        return Float.hashCode(f);
    }

    @Override
    public String toString() {
        return r.toString-impl(this.a);
    }

    public static String toString-impl(float f) {
        if(f == r.b) {
            return "LineHeightStyle.Alignment.Top";
        }
        if(f == r.c) {
            return "LineHeightStyle.Alignment.Center";
        }
        if(f == r.d) {
            return "LineHeightStyle.Alignment.Proportional";
        }
        return f == r.e ? "LineHeightStyle.Alignment.Bottom" : "LineHeightStyle.Alignment(topPercentage = " + f + ')';
    }

    public final float unbox-impl() {
        return this.a;
    }
}

