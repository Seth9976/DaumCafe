package androidx.recyclerview.widget;

import android.util.SparseArray;
import java.util.List;

public final class d2 implements f2 {
    public final SparseArray a;

    public d2() {
        super();
        this.a = new SparseArray();
    }

    @Override  // androidx.recyclerview.widget.f2
    public e2 createViewTypeWrapper(C0 c00) {
        return new c2(this, c00);
    }

    @Override  // androidx.recyclerview.widget.f2
    public C0 getWrapperForGlobalType(int v) {
        List list0 = (List)this.a.get(v);
        if(list0 == null || list0.isEmpty()) {
            throw new IllegalArgumentException("Cannot find the wrapper for global view type " + v);
        }
        return (C0)list0.get(0);
    }
}

