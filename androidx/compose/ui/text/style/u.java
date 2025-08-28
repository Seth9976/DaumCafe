package androidx.compose.ui.text.style;

public final class u {
    public static final t Companion;
    public final int a;
    public static final int b;
    public static final int c;
    public static final int d;

    static {
        u.Companion = new t(null);
        u.b = 1;
        u.c = 16;
        u.d = 17;
    }

    public u(int v) {
        super();
        this.a = v;
    }

    public static final int access$getBoth$cp() {
        return u.d;
    }

    public static final int access$getFirstLineTop$cp() {
        return u.b;
    }

    public static final int access$getLastLineBottom$cp() {
        return u.c;
    }

    public static final int access$getNone$cp() [...] // Inlined contents

    public static final u box-impl(int v) {
        return new u(v);
    }

    @Override
    public boolean equals(Object object0) {
        return u.equals-impl(this.a, object0);
    }

    public static boolean equals-impl(int v, Object object0) {
        return object0 instanceof u ? v == ((u)object0).unbox-impl() : false;
    }

    public static final boolean equals-impl0(int v, int v1) {
        return v == v1;
    }

    @Override
    public int hashCode() {
        return u.hashCode-impl(this.a);
    }

    public static int hashCode-impl(int v) {
        return v;
    }

    public static final boolean isTrimFirstLineTop-impl$ui_text_release(int v) {
        return (v & 1) > 0;
    }

    public static final boolean isTrimLastLineBottom-impl$ui_text_release(int v) {
        return (v & 16) > 0;
    }

    @Override
    public String toString() {
        return u.toString-impl(this.a);
    }

    public static String toString-impl(int v) {
        if(v == u.b) {
            return "LineHeightStyle.Trim.FirstLineTop";
        }
        if(v == u.c) {
            return "LineHeightStyle.Trim.LastLineBottom";
        }
        if(v == u.d) {
            return "LineHeightStyle.Trim.Both";
        }
        return v == 0 ? "LineHeightStyle.Trim.None" : "Invalid";
    }

    public final int unbox-impl() {
        return this.a;
    }
}

