package androidx.compose.ui.text;

public final class V {
    public static final U Companion;
    public final int a;
    public static final int b;

    static {
        V.Companion = new U(null);
        V.b = 1;
    }

    public V(int v) {
        super();
        this.a = v;
    }

    public static final int access$getCharacter$cp() [...] // Inlined contents

    public static final int access$getWord$cp() {
        return V.b;
    }

    public static final V box-impl(int v) {
        return new V(v);
    }

    @Override
    public boolean equals(Object object0) {
        return V.equals-impl(this.a, object0);
    }

    public static boolean equals-impl(int v, Object object0) {
        return object0 instanceof V ? v == ((V)object0).unbox-impl() : false;
    }

    public static final boolean equals-impl0(int v, int v1) {
        return v == v1;
    }

    @Override
    public int hashCode() {
        return V.hashCode-impl(this.a);
    }

    public static int hashCode-impl(int v) {
        return v;
    }

    @Override
    public String toString() {
        return V.toString-impl(this.a);
    }

    public static String toString-impl(int v) {
        return "TextGranularity(value=" + v + ')';
    }

    public final int unbox-impl() {
        return this.a;
    }
}

