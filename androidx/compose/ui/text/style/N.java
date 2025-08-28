package androidx.compose.ui.text.style;

public final class n {
    public static final m Companion;
    public final int a;
    public static final int b;
    public static final int c;
    public static final int d;

    static {
        n.Companion = new m(null);
        n.b = 1;
        n.c = 2;
        n.d = 0;
    }

    public n(int v) {
        super();
        this.a = v;
    }

    public static final int access$getDefault$cp() {
        return n.b;
    }

    public static final int access$getPhrase$cp() {
        return n.c;
    }

    public static final int access$getUnspecified$cp() {
        return n.d;
    }

    public static final n box-impl(int v) {
        return new n(v);
    }

    public static int constructor-impl(int v) [...] // Inlined contents

    @Override
    public boolean equals(Object object0) {
        return n.equals-impl(this.a, object0);
    }

    public static boolean equals-impl(int v, Object object0) {
        return object0 instanceof n ? v == ((n)object0).unbox-impl() : false;
    }

    public static final boolean equals-impl0(int v, int v1) {
        return v == v1;
    }

    @Override
    public int hashCode() {
        return n.hashCode-impl(this.a);
    }

    public static int hashCode-impl(int v) {
        return v;
    }

    @Override
    public String toString() {
        return n.toString-impl(this.a);
    }

    public static String toString-impl(int v) {
        if(n.equals-impl0(v, n.b)) {
            return "WordBreak.None";
        }
        if(n.equals-impl0(v, n.c)) {
            return "WordBreak.Phrase";
        }
        return n.equals-impl0(v, n.d) ? "WordBreak.Unspecified" : "Invalid";
    }

    public final int unbox-impl() {
        return this.a;
    }
}

