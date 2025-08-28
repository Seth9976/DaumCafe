package androidx.databinding;

public final class b extends n {
    public final c b;

    public b(c c0) {
        this.b = c0;
        super();
    }

    @Override  // androidx.databinding.n
    public void onPropertyChanged(o o0, int v) {
        this.b.notifyChange();
    }
}

