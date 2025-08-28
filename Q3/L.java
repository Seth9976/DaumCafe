package Q3;

import j4.Y;
import java.util.Collection;
import java.util.HashMap;
import r3.j0;

public final class l extends a {
    public final int d;
    public final int e;
    public final int[] f;
    public final int[] g;
    public final j0[] h;
    public final Object[] i;
    public final HashMap j;

    public l(Collection collection0, l0 l00, boolean z) {
        super(z, l00);
        int v = collection0.size();
        this.f = new int[v];
        this.g = new int[v];
        this.h = new j0[v];
        this.i = new Object[v];
        this.j = new HashMap();
        int v1 = 0;
        int v2 = 0;
        int v3 = 0;
        for(Object object0: collection0) {
            this.h[v3] = ((o)object0).mediaSource.getTimeline();
            this.g[v3] = v1;
            this.f[v3] = v2;
            v1 += this.h[v3].getWindowCount();
            v2 += this.h[v3].getPeriodCount();
            this.i[v3] = ((o)object0).uid;
            this.j.put(((o)object0).uid, v3);
            ++v3;
        }
        this.d = v1;
        this.e = v2;
    }

    @Override  // Q3.a
    public final int a(Object object0) {
        Integer integer0 = (Integer)this.j.get(object0);
        return integer0 == null ? -1 : ((int)integer0);
    }

    @Override  // Q3.a
    public final int b(int v) {
        return Y.binarySearchFloor(this.f, v + 1, false, false);
    }

    @Override  // Q3.a
    public final int c(int v) {
        return Y.binarySearchFloor(this.g, v + 1, false, false);
    }

    @Override  // Q3.a
    public final Object d(int v) {
        return this.i[v];
    }

    @Override  // Q3.a
    public final int e(int v) {
        return this.f[v];
    }

    @Override  // Q3.a
    public final int f(int v) {
        return this.g[v];
    }

    @Override  // r3.j0
    public int getPeriodCount() {
        return this.e;
    }

    @Override  // r3.j0
    public int getWindowCount() {
        return this.d;
    }

    @Override  // Q3.a
    public final j0 i(int v) {
        return this.h[v];
    }
}

