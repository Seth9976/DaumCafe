package I2;

import D2.m;
import D2.r;
import androidx.core.util.i;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public final class d0 implements X {
    public final List a;
    public final i b;

    public d0(List list0, i i0) {
        super();
        this.a = list0;
        this.b = i0;
    }

    @Override  // I2.X
    public W buildLoadData(Object object0, int v, int v1, r r0) {
        List list0 = this.a;
        int v2 = list0.size();
        ArrayList arrayList0 = new ArrayList(v2);
        m m0 = null;
        for(int v3 = 0; v3 < v2; ++v3) {
            X x0 = (X)list0.get(v3);
            if(x0.handles(object0)) {
                W w0 = x0.buildLoadData(object0, v, v1, r0);
                if(w0 != null) {
                    m0 = w0.sourceKey;
                    arrayList0.add(w0.fetcher);
                }
            }
        }
        return arrayList0.isEmpty() || m0 == null ? null : new W(m0, new c0(arrayList0, this.b));
    }

    @Override  // I2.X
    public boolean handles(Object object0) {
        for(Object object1: this.a) {
            if(((X)object1).handles(object0)) {
                return true;
            }
            if(false) {
                break;
            }
        }
        return false;
    }

    @Override
    public String toString() {
        return "MultiModelLoader{modelLoaders=" + Arrays.toString(this.a.toArray()) + '}';
    }
}

