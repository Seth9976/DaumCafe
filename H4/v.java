package h4;

public abstract class v implements w {
    public final x a;

    public v() {
        super();
        this.a = new x();
    }

    public abstract q a(x arg1);

    @Override  // h4.w
    @Deprecated
    public final void clearAllDefaultRequestProperties() {
        this.a.clear();
    }

    @Override  // h4.w
    @Deprecated
    public final void clearDefaultRequestProperty(String s) {
        this.a.remove(s);
    }

    @Override  // h4.w
    public i createDataSource() {
        return this.createDataSource();
    }

    @Override  // h4.w
    public final y createDataSource() {
        return this.a(this.a);
    }

    @Override  // h4.w
    public final x getDefaultRequestProperties() {
        return this.a;
    }

    @Override  // h4.w
    @Deprecated
    public final void setDefaultRequestProperty(String s, String s1) {
        this.a.set(s, s1);
    }
}

