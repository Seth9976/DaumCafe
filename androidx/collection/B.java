package androidx.collection;

public final class b extends q {
    public final int e;
    public final f f;

    public b(f f0, int v) {
        this.e = v;
        if(v != 1) {
            this.f = f0;
            super(f0.size());
            return;
        }
        this.f = f0;
        super(f0.size());
    }

    @Override  // androidx.collection.q
    public final Object a(int v) {
        return this.e == 0 ? this.f.keyAt(v) : this.f.valueAt(v);
    }

    @Override  // androidx.collection.q
    public final void b(int v) {
        if(this.e != 0) {
            this.f.removeAt(v);
            return;
        }
        this.f.removeAt(v);
    }
}

