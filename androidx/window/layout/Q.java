package androidx.window.layout;

public final class q {
    public static final p Companion;
    public static final q FLAT;
    public static final q HALF_OPENED;
    public final String a;

    static {
        q.Companion = new p(null);
        q.FLAT = new q("FLAT");
        q.HALF_OPENED = new q("HALF_OPENED");
    }

    public q(String s) {
        super();
        this.a = s;
    }

    @Override
    public String toString() {
        return this.a;
    }
}

