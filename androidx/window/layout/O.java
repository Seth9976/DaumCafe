package androidx.window.layout;

public final class o {
    public static final n Companion;
    public static final o HORIZONTAL;
    public static final o VERTICAL;
    public final String a;

    static {
        o.Companion = new n(null);
        o.VERTICAL = new o("VERTICAL");
        o.HORIZONTAL = new o("HORIZONTAL");
    }

    public o(String s) {
        super();
        this.a = s;
    }

    @Override
    public String toString() {
        return this.a;
    }
}

