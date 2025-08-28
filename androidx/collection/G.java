package androidx.collection;

public final class g extends q {
    public final h e;

    public g(h h0) {
        this.e = h0;
        super(h0.get_size$collection());
    }

    @Override  // androidx.collection.q
    public final Object a(int v) {
        return this.e.valueAt(v);
    }

    @Override  // androidx.collection.q
    public final void b(int v) {
        this.e.removeAt(v);
    }
}

