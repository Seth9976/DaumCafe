package androidx.compose.foundation.content;

public final class f {
    public static final e Companion;
    public final int a;
    public static final int b;
    public static final int c;
    public static final int d;

    static {
        f.Companion = new e(null);
        f.b = 0;
        f.c = 1;
        f.d = 2;
    }

    public f(int v) {
        super();
        this.a = v;
    }

    public static final int access$getClipboard$cp() {
        return f.d;
    }

    public static final int access$getDragAndDrop$cp() {
        return f.c;
    }

    public static final int access$getKeyboard$cp() {
        return f.b;
    }

    public static final f box-impl(int v) {
        return new f(v);
    }

    public static int constructor-impl(int v) [...] // Inlined contents

    @Override
    public boolean equals(Object object0) {
        return f.equals-impl(this.a, object0);
    }

    public static boolean equals-impl(int v, Object object0) {
        return object0 instanceof f ? v == ((f)object0).unbox-impl() : false;
    }

    public static final boolean equals-impl0(int v, int v1) {
        return v == v1;
    }

    @Override
    public int hashCode() {
        return f.hashCode-impl(this.a);
    }

    public static int hashCode-impl(int v) {
        return v;
    }

    @Override
    public String toString() {
        return f.toString-impl(this.a);
    }

    public static String toString-impl(int v) {
        if(f.equals-impl0(v, f.b)) {
            return "Source.Keyboard";
        }
        if(f.equals-impl0(v, f.c)) {
            return "Source.DragAndDrop";
        }
        return f.equals-impl0(v, f.d) ? "Source.Clipboard" : "Invalid (" + v + ')';
    }

    public final int unbox-impl() {
        return this.a;
    }
}

