package androidx.glance.text;

public final class c {
    public static final int $stable;
    public static final b Companion;
    public final String a;
    public static final c b;
    public static final c c;
    public static final c d;
    public static final c e;

    static {
        c.Companion = new b(null);
        c.b = new c("serif");
        c.c = new c("sans-serif");
        c.d = new c("monospace");
        c.e = new c("cursive");
    }

    public c(String s) {
        super();
        this.a = s;
    }

    public static final c access$getCursive$cp() {
        return c.e;
    }

    public static final c access$getMonospace$cp() {
        return c.d;
    }

    public static final c access$getSansSerif$cp() {
        return c.c;
    }

    public static final c access$getSerif$cp() {
        return c.b;
    }

    public final String getFamily() {
        return this.a;
    }

    @Override
    public String toString() {
        return this.a;
    }
}

