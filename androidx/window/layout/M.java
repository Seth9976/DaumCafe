package androidx.window.layout;

public final class m {
    public static final l Companion;
    public static final m FULL;
    public static final m NONE;
    public final String a;

    static {
        m.Companion = new l(null);
        m.NONE = new m("NONE");
        m.FULL = new m("FULL");
    }

    public m(String s) {
        super();
        this.a = s;
    }

    @Override
    public String toString() {
        return this.a;
    }
}

