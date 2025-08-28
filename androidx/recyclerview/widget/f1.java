package androidx.recyclerview.widget;

import androidx.collection.G;

public final class F1 implements L1 {
    public final G a;
    public final G1 b;

    public F1(G1 g10) {
        super();
        this.b = g10;
        this.a = new G();
    }

    @Override  // androidx.recyclerview.widget.L1
    public long localToGlobal(long v) {
        G g0 = this.a;
        Long long0 = (Long)g0.get(v);
        if(long0 == null) {
            long v1 = this.b.a;
            this.b.a = v1 + 1L;
            long0 = v1;
            g0.put(v, long0);
        }
        return (long)long0;
    }
}

