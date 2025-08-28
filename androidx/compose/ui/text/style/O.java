package androidx.compose.ui.text.style;

public final class o {
    public static final h Companion;
    public final int a;
    public static final int b;
    public static final int c;
    public static final int d;

    static {
        o.Companion = new h(null);
        o.b = p.access$packBytes(j.Companion.getSimple-fcGXIks(), l.Companion.getNormal-usljTpc(), n.Companion.getDefault-jp8hJ3c());
        o.c = p.access$packBytes(j.Companion.getBalanced-fcGXIks(), l.Companion.getLoose-usljTpc(), n.Companion.getPhrase-jp8hJ3c());
        o.d = p.access$packBytes(j.Companion.getHighQuality-fcGXIks(), l.Companion.getStrict-usljTpc(), n.Companion.getDefault-jp8hJ3c());
    }

    public o(int v) {
        super();
        this.a = v;
    }

    public static final int access$getHeading$cp() {
        return o.c;
    }

    public static final int access$getParagraph$cp() {
        return o.d;
    }

    public static final int access$getSimple$cp() {
        return o.b;
    }

    public static final int access$getUnspecified$cp() [...] // Inlined contents

    public static final o box-impl(int v) {
        return new o(v);
    }

    public static int constructor-impl(int v, int v1, int v2) {
        return v | v1 << 8 | v2 << 16;
    }

    public static final int copy-gijOMQM(int v, int v1, int v2, int v3) {
        return o.constructor-impl(v1, v2, v3);
    }

    public static int copy-gijOMQM$default(int v, int v1, int v2, int v3, int v4, Object object0) {
        if((v4 & 1) != 0) {
            v1 = o.getStrategy-fcGXIks(v);
        }
        if((v4 & 2) != 0) {
            v2 = o.getStrictness-usljTpc(v);
        }
        if((v4 & 4) != 0) {
            v3 = o.getWordBreak-jp8hJ3c(v);
        }
        return o.copy-gijOMQM(v, v1, v2, v3);
    }

    @Override
    public boolean equals(Object object0) {
        return o.equals-impl(this.a, object0);
    }

    public static boolean equals-impl(int v, Object object0) {
        return object0 instanceof o ? v == ((o)object0).unbox-impl() : false;
    }

    public static final boolean equals-impl0(int v, int v1) {
        return v == v1;
    }

    public static final int getStrategy-fcGXIks(int v) {
        return v & 0xFF;
    }

    public static final int getStrictness-usljTpc(int v) {
        return v >> 8 & 0xFF;
    }

    public static final int getWordBreak-jp8hJ3c(int v) {
        return v >> 16 & 0xFF;
    }

    @Override
    public int hashCode() {
        return o.hashCode-impl(this.a);
    }

    public static int hashCode-impl(int v) {
        return v;
    }

    @Override
    public String toString() {
        return o.toString-impl(this.a);
    }

    public static String toString-impl(int v) {
        return "LineBreak(strategy=" + j.toString-impl(o.getStrategy-fcGXIks(v)) + ", strictness=" + l.toString-impl(o.getStrictness-usljTpc(v)) + ", wordBreak=" + n.toString-impl(o.getWordBreak-jp8hJ3c(v)) + ')';
    }

    public final int unbox-impl() {
        return this.a;
    }
}

