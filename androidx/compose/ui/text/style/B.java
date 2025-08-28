package androidx.compose.ui.text.style;

public final class b {
    public static final a Companion;
    public final float a;
    public static final float b;
    public static final float c;
    public static final float d;

    static {
        b.Companion = new a(null);
        b.b = 0.5f;
        b.c = -0.5f;
        b.d = 0.0f;
    }

    public b(float f) {
        super();
        this.a = f;
    }

    public static final float access$getNone$cp() {
        return b.d;
    }

    public static final float access$getSubscript$cp() {
        return b.c;
    }

    public static final float access$getSuperscript$cp() {
        return b.b;
    }

    public static final b box-impl(float f) {
        return new b(f);
    }

    public static float constructor-impl(float f) [...] // Inlined contents

    @Override
    public boolean equals(Object object0) {
        return b.equals-impl(this.a, object0);
    }

    public static boolean equals-impl(float f, Object object0) {
        return object0 instanceof b ? Float.compare(f, ((b)object0).unbox-impl()) == 0 : false;
    }

    public static final boolean equals-impl0(float f, float f1) {
        return Float.compare(f, f1) == 0;
    }

    public final float getMultiplier() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return b.hashCode-impl(this.a);
    }

    public static int hashCode-impl(float f) {
        return Float.hashCode(f);
    }

    @Override
    public String toString() {
        return "BaselineShift(multiplier=" + this.a + ')';
    }

    public static String toString-impl(float f) [...] // Inlined contents

    public final float unbox-impl() {
        return this.a;
    }
}

