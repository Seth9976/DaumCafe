package androidx.compose.ui.input.nestedscroll;

public final class e {
    public static final d Companion;
    public final int a;
    public static final int b;
    public static final int c;
    public static final int d;
    public static final int e;
    public static final int f;
    public static final int g;

    static {
        e.Companion = new d(null);
        e.b = 1;
        e.c = 2;
        e.d = 1;
        e.e = 2;
        e.f = 3;
        e.g = 1;
    }

    public e(int v) {
        super();
        this.a = v;
    }

    public static final int access$getDrag$cp() {
        return e.d;
    }

    public static final int access$getFling$cp() {
        return e.e;
    }

    public static final int access$getRelocate$cp() {
        return e.f;
    }

    public static final int access$getSideEffect$cp() {
        return e.c;
    }

    public static final int access$getUserInput$cp() {
        return e.b;
    }

    public static final int access$getWheel$cp() {
        return e.g;
    }

    public static final e box-impl(int v) {
        return new e(v);
    }

    public static int constructor-impl(int v) [...] // Inlined contents

    @Override
    public boolean equals(Object object0) {
        return e.equals-impl(this.a, object0);
    }

    public static boolean equals-impl(int v, Object object0) {
        return object0 instanceof e ? v == ((e)object0).unbox-impl() : false;
    }

    public static final boolean equals-impl0(int v, int v1) {
        return v == v1;
    }

    @Override
    public int hashCode() {
        return e.hashCode-impl(this.a);
    }

    public static int hashCode-impl(int v) {
        return v;
    }

    @Override
    public String toString() {
        return e.toString-impl(this.a);
    }

    public static String toString-impl(int v) {
        if(e.equals-impl0(v, e.b)) {
            return "UserInput";
        }
        if(e.equals-impl0(v, e.c)) {
            return "SideEffect";
        }
        return e.equals-impl0(v, e.f) ? "Relocate" : "Invalid";
    }

    public final int unbox-impl() {
        return this.a;
    }
}

