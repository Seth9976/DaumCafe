package n4;

public final class a {
    public final String a;
    public final boolean b;

    @Deprecated
    public a(String s, boolean z) {
        super();
        this.a = s;
        this.b = z;
    }

    public String getId() {
        return this.a;
    }

    public boolean isLimitAdTrackingEnabled() {
        return this.b;
    }

    @Override
    public String toString() {
        return "{" + this.a + "}" + this.b;
    }
}

