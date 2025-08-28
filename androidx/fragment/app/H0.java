package androidx.fragment.app;

public final class h0 extends V {
    public final A0 b;

    public h0(A0 a00) {
        this.b = a00;
        super();
    }

    @Override  // androidx.fragment.app.V
    public J instantiate(ClassLoader classLoader0, String s) {
        return this.b.getHost().instantiate(this.b.getHost().getContext(), s, null);
    }
}

