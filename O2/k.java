package o2;

import java.util.List;
import s2.d;
import x2.a;

public final class k extends m {
    public final d i;

    public k(List list0) {
        super(list0);
        int v1 = 0;
        for(int v = 0; v < list0.size(); ++v) {
            d d0 = (d)((a)list0.get(v)).startValue;
            if(d0 != null) {
                v1 = Math.max(v1, d0.getSize());
            }
        }
        this.i = new d(new float[v1], new int[v1]);
    }

    @Override  // o2.f
    public final Object getValue(a a0, float f) {
        this.i.lerp(((d)a0.startValue), ((d)a0.endValue), f);
        return this.i;
    }
}

