package androidx.compose.foundation.text.input;

public final class w {
    public static final v Companion;
    public final int a;
    public static final int b;

    static {
        w.Companion = new v(null);
        w.b = 1;
    }

    public w(int v) {
        super();
        this.a = v;
    }

    public static final int access$getHandwritingDeletePreview$cp() {
        return w.b;
    }

    public static final int access$getHandwritingSelectPreview$cp() [...] // Inlined contents

    public static final w box-impl(int v) {
        return new w(v);
    }

    @Override
    public boolean equals(Object object0) {
        return w.equals-impl(this.a, object0);
    }

    public static boolean equals-impl(int v, Object object0) {
        return object0 instanceof w ? v == ((w)object0).unbox-impl() : false;
    }

    public static final boolean equals-impl0(int v, int v1) {
        return v == v1;
    }

    @Override
    public int hashCode() {
        return w.hashCode-impl(this.a);
    }

    public static int hashCode-impl(int v) {
        return v;
    }

    @Override
    public String toString() {
        return w.toString-impl(this.a);
    }

    public static String toString-impl(int v) {
        return "TextHighlightType(value=" + v + ')';
    }

    public final int unbox-impl() {
        return this.a;
    }
}

