package androidx.recyclerview.widget;

import android.util.SparseArray;
import java.util.ArrayList;
import java.util.List;

public final class c2 implements e2 {
    public final C0 a;
    public final d2 b;

    public c2(d2 d20, C0 c00) {
        super();
        this.b = d20;
        this.a = c00;
    }

    @Override  // androidx.recyclerview.widget.e2
    public void dispose() {
        SparseArray sparseArray0 = this.b.a;
        for(int v = sparseArray0.size() - 1; v >= 0; --v) {
            List list0 = (List)sparseArray0.valueAt(v);
            if(list0.remove(this.a) && list0.isEmpty()) {
                sparseArray0.removeAt(v);
            }
        }
    }

    @Override  // androidx.recyclerview.widget.e2
    public int globalToLocal(int v) {
        return v;
    }

    @Override  // androidx.recyclerview.widget.e2
    public int localToGlobal(int v) {
        d2 d20 = this.b;
        List list0 = (List)d20.a.get(v);
        if(list0 == null) {
            list0 = new ArrayList();
            d20.a.put(v, list0);
        }
        C0 c00 = this.a;
        if(!list0.contains(c00)) {
            list0.add(c00);
        }
        return v;
    }
}

