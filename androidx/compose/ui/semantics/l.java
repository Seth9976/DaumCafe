package androidx.compose.ui.semantics;

public final class l {
    public static final k Companion;
    public final int a;
    public static final int b;
    public static final int c;
    public static final int d;
    public static final int e;
    public static final int f;
    public static final int g;

    static {
        l.Companion = new k(null);
        l.b = 1;
        l.c = 2;
        l.d = 3;
        l.e = 4;
        l.f = 5;
        l.g = 6;
    }

    public l(int v) {
        super();
        this.a = v;
    }

    public static final int access$getButton$cp() [...] // Inlined contents

    public static final int access$getCheckbox$cp() {
        return l.b;
    }

    public static final int access$getDropdownList$cp() {
        return l.g;
    }

    public static final int access$getImage$cp() {
        return l.f;
    }

    public static final int access$getRadioButton$cp() {
        return l.d;
    }

    public static final int access$getSwitch$cp() {
        return l.c;
    }

    public static final int access$getTab$cp() {
        return l.e;
    }

    public static final l box-impl(int v) {
        return new l(v);
    }

    @Override
    public boolean equals(Object object0) {
        return l.equals-impl(this.a, object0);
    }

    public static boolean equals-impl(int v, Object object0) {
        return object0 instanceof l ? v == ((l)object0).unbox-impl() : false;
    }

    public static final boolean equals-impl0(int v, int v1) {
        return v == v1;
    }

    @Override
    public int hashCode() {
        return l.hashCode-impl(this.a);
    }

    public static int hashCode-impl(int v) {
        return v;
    }

    @Override
    public String toString() {
        return l.toString-impl(this.a);
    }

    public static String toString-impl(int v) {
        if(l.equals-impl0(v, 0)) {
            return "Button";
        }
        if(l.equals-impl0(v, l.b)) {
            return "Checkbox";
        }
        if(l.equals-impl0(v, l.c)) {
            return "Switch";
        }
        if(l.equals-impl0(v, l.d)) {
            return "RadioButton";
        }
        if(l.equals-impl0(v, l.e)) {
            return "Tab";
        }
        if(l.equals-impl0(v, l.f)) {
            return "Image";
        }
        return l.equals-impl0(v, l.g) ? "DropdownList" : "Unknown";
    }

    public final int unbox-impl() {
        return this.a;
    }
}

