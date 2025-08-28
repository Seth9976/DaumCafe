package androidx.recyclerview.widget;

import android.util.SparseArray;

public final class b2 implements f2 {
    public final SparseArray a;
    public int b;

    public b2() {
        super();
        this.a = new SparseArray();
        this.b = 0;
    }

    @Override  // androidx.recyclerview.widget.f2
    public e2 createViewTypeWrapper(C0 c00) {
        return new a2(this, c00);
    }

    @Override  // androidx.recyclerview.widget.f2
    public C0 getWrapperForGlobalType(int v) {
        C0 c00 = (C0)this.a.get(v);
        if(c00 == null) {
            throw new IllegalArgumentException("Cannot find the wrapper for global view type " + v);
        }
        return c00;
    }
}

