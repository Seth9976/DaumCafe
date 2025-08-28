package androidx.window.layout;

public final class u {
    public static final t Companion;
    public final String a;
    public static final u b;
    public static final u c;

    static {
        u.Companion = new t(null);
        u.b = new u("FOLD");
        u.c = new u("HINGE");
    }

    public u(String s) {
        super();
        this.a = s;
    }

    public static final u access$getFOLD$cp() {
        return u.b;
    }

    public static final u access$getHINGE$cp() {
        return u.c;
    }

    @Override
    public String toString() {
        return this.a;
    }
}

