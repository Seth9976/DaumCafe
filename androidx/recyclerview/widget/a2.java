package androidx.recyclerview.widget;

import android.util.SparseArray;
import android.util.SparseIntArray;
import net.daum.android.cafe.widget.errorlayout.d;

public final class a2 implements e2 {
    public final SparseIntArray a;
    public final SparseIntArray b;
    public final C0 c;
    public final b2 d;

    public a2(b2 b20, C0 c00) {
        super();
        this.d = b20;
        this.a = new SparseIntArray(1);
        this.b = new SparseIntArray(1);
        this.c = c00;
    }

    @Override  // androidx.recyclerview.widget.e2
    public void dispose() {
        SparseArray sparseArray0 = this.d.a;
        for(int v = sparseArray0.size() - 1; v >= 0; --v) {
            if(((C0)sparseArray0.valueAt(v)) == this.c) {
                sparseArray0.removeAt(v);
            }
        }
    }

    @Override  // androidx.recyclerview.widget.e2
    public int globalToLocal(int v) {
        SparseIntArray sparseIntArray0 = this.b;
        int v1 = sparseIntArray0.indexOfKey(v);
        if(v1 >= 0) {
            return sparseIntArray0.valueAt(v1);
        }
        StringBuilder stringBuilder0 = d.f(v, "requested global type ", " does not belong to the adapter:");
        stringBuilder0.append(this.c.adapter);
        throw new IllegalStateException(stringBuilder0.toString());
    }

    @Override  // androidx.recyclerview.widget.e2
    public int localToGlobal(int v) {
        SparseIntArray sparseIntArray0 = this.a;
        int v1 = sparseIntArray0.indexOfKey(v);
        if(v1 > -1) {
            return sparseIntArray0.valueAt(v1);
        }
        int v2 = this.d.b;
        this.d.b = v2 + 1;
        this.d.a.put(v2, this.c);
        sparseIntArray0.put(v, v2);
        this.b.put(v2, v);
        return v2;
    }
}

