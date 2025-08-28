package androidx.compose.foundation.text.input;

public final class y {
    public static final x Companion;
    public final int a;
    public static final int b;
    public static final int c;
    public static final int d;

    static {
        y.Companion = new x(null);
        y.b = 0;
        y.c = 1;
        y.d = 2;
    }

    public y(int v) {
        super();
        this.a = v;
    }

    public static final int access$getHidden$cp() {
        return y.d;
    }

    public static final int access$getRevealLastTyped$cp() {
        return y.c;
    }

    public static final int access$getVisible$cp() {
        return y.b;
    }

    public static final y box-impl(int v) {
        return new y(v);
    }

    public static int constructor-impl(int v) [...] // Inlined contents

    @Override
    public boolean equals(Object object0) {
        return y.equals-impl(this.a, object0);
    }

    public static boolean equals-impl(int v, Object object0) {
        return object0 instanceof y ? v == ((y)object0).unbox-impl() : false;
    }

    public static final boolean equals-impl0(int v, int v1) {
        return v == v1;
    }

    public final int getValue() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return y.hashCode-impl(this.a);
    }

    public static int hashCode-impl(int v) {
        return v;
    }

    @Override
    public String toString() {
        return y.toString-impl(this.a);
    }

    public static String toString-impl(int v) {
        return "TextObfuscationMode(value=" + v + ')';
    }

    public final int unbox-impl() {
        return this.a;
    }
}

