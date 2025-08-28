package coil.decode;

public final class l {
    public static final k Companion;
    public static final l NONE;
    public final boolean a;
    public final int b;

    static {
        l.Companion = new k(null);
        l.NONE = new l(false, 0);
    }

    public l(boolean z, int v) {
        super();
        this.a = z;
        this.b = v;
    }

    public final int getRotationDegrees() {
        return this.b;
    }

    public final boolean isFlipped() {
        return this.a;
    }
}

